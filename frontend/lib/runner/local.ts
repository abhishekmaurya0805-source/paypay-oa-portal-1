import { execFile } from 'node:child_process';
import { mkdtemp, rm, writeFile } from 'node:fs/promises';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import type { RawRun } from './types';

const COMPILE_TIMEOUT_MS = 30_000;
const RUN_TIMEOUT_MS = 5_000;

interface ExecResult { code: number | null; killed: boolean; stdout: string; stderr: string; timeMs: number }

function exec(cmd: string, args: string[], cwd: string, input?: string, timeout = RUN_TIMEOUT_MS): Promise<ExecResult> {
  return new Promise((resolve) => {
    const started = Date.now();
    const child = execFile(cmd, args, { cwd, timeout, maxBuffer: 1024 * 1024 }, (error, stdout, stderr) => {
      const err = error as (NodeJS.ErrnoException & { killed?: boolean; code?: number | string }) | null;
      resolve({
        code: err ? (typeof err.code === 'number' ? err.code : 1) : 0,
        killed: Boolean(err?.killed),
        stdout: String(stdout),
        stderr: String(stderr),
        timeMs: Date.now() - started,
      });
    });
    child.stdin?.on('error', () => {});
    child.stdin?.end(input ?? '');
  });
}

export interface LocalOptions {
  /** JDK home to use (its bin/ folder). Defaults to RUNNER_JAVA_HOME, then JAVA_HOME, then whatever is on PATH. */
  javaHome?: string;
  /** javac --release level. Defaults to RUNNER_JAVA_RELEASE; when neither is set javac uses the JDK's own level. */
  release?: number;
}

function tool(name: 'javac' | 'java', javaHome?: string): string {
  const home = javaHome ?? process.env.RUNNER_JAVA_HOME ?? process.env.JAVA_HOME;
  return home ? join(home, 'bin', name) : name;
}

/**
 * Development-only runner: compiles with the local JDK and runs each test in a child process.
 * It is NOT a sandbox. Only enable it on your own machine (see api/run/route.ts).
 */
export async function runLocal(source: string, stdins: string[], options: LocalOptions = {}): Promise<RawRun[]> {
  const dir = await mkdtemp(join(tmpdir(), 'oa-runner-'));
  try {
    await writeFile(join(dir, 'Main.java'), source);
    const release = options.release ?? (process.env.RUNNER_JAVA_RELEASE ? Number(process.env.RUNNER_JAVA_RELEASE) : undefined);
    const javacArgs = [...(release ? ['--release', String(release)] : []), '-nowarn', 'Main.java'];
    const compiled = await exec(tool('javac', options.javaHome), javacArgs, dir, undefined, COMPILE_TIMEOUT_MS);
    if (compiled.code !== 0) {
      const failure: RawRun = { status: 'compile_error', stdout: '', stderr: '', compileOutput: compiled.stderr || compiled.stdout, timeMs: null };
      return stdins.map(() => failure);
    }
    const runs: RawRun[] = [];
    for (const stdin of stdins) {
      const r = await exec(tool('java', options.javaHome), ['-Xmx128m', '-cp', dir, 'Main'], dir, stdin);
      let status: RawRun['status'] = 'ok';
      if (r.killed) status = 'time_limit';
      else if (r.code !== 0) status = 'runtime_error';
      runs.push({ status, stdout: r.stdout, stderr: r.stderr, compileOutput: '', timeMs: r.timeMs });
    }
    return runs;
  } finally {
    await rm(dir, { recursive: true, force: true });
  }
}
