import type { RawRun } from './types';

const POLL_INTERVAL_MS = 800;
const MAX_POLLS = 40;

interface Judge0Config { url: string; apiKey?: string; languageId: number }

export function judge0Config(env: NodeJS.ProcessEnv = process.env): Judge0Config | null {
  const url = env.JUDGE0_URL?.replace(/\/+$/, '');
  if (!url) return null;
  return { url, apiKey: env.JUDGE0_API_KEY, languageId: Number(env.JUDGE0_LANGUAGE_ID ?? 62) };
}

const b64 = (s: string) => Buffer.from(s, 'utf8').toString('base64');
const unb64 = (s: string | null | undefined) => (s ? Buffer.from(s, 'base64').toString('utf8') : '');

function headers(cfg: Judge0Config): Record<string, string> {
  const h: Record<string, string> = { 'Content-Type': 'application/json' };
  if (cfg.apiKey) {
    if (cfg.url.includes('rapidapi')) {
      h['X-RapidAPI-Key'] = cfg.apiKey;
      h['X-RapidAPI-Host'] = new URL(cfg.url).host;
    } else {
      h['X-Auth-Token'] = cfg.apiKey;
    }
  }
  return h;
}

interface Judge0Submission {
  token: string;
  status: { id: number; description: string };
  stdout?: string | null;
  stderr?: string | null;
  compile_output?: string | null;
  message?: string | null;
  time?: string | null;
}

function toRaw(s: Judge0Submission): RawRun {
  const id = s.status.id;
  let status: RawRun['status'] = 'ok';
  if (id === 6) status = 'compile_error';
  else if (id === 5) status = 'time_limit';
  else if (id >= 7 && id <= 12) status = 'runtime_error';
  else if (id > 12) status = 'error';
  return {
    status,
    stdout: unb64(s.stdout),
    stderr: unb64(s.stderr) || unb64(s.message),
    compileOutput: unb64(s.compile_output),
    timeMs: s.time ? Math.round(Number(s.time) * 1000) : null,
  };
}

/** Sends one submission per stdin to a Judge0 server (self-hosted or RapidAPI) and waits for all of them. */
export async function runJudge0(cfg: Judge0Config, source: string, stdins: string[]): Promise<RawRun[]> {
  const submissions = stdins.map((stdin) => ({
    language_id: cfg.languageId,
    source_code: b64(source),
    stdin: b64(stdin),
    cpu_time_limit: 2,
    wall_time_limit: 6,
    memory_limit: 128_000,
  }));
  const created = await fetch(`${cfg.url}/submissions/batch?base64_encoded=true`, {
    method: 'POST',
    headers: headers(cfg),
    body: JSON.stringify({ submissions }),
  });
  if (!created.ok) throw new Error(`Judge0 rejected the submission (HTTP ${created.status})`);
  const tokens = ((await created.json()) as { token: string }[]).map((t) => t.token);

  const query = `tokens=${tokens.join(',')}&base64_encoded=true&fields=token,status,stdout,stderr,compile_output,message,time`;
  for (let attempt = 0; attempt < MAX_POLLS; attempt++) {
    await new Promise((r) => setTimeout(r, POLL_INTERVAL_MS));
    const res = await fetch(`${cfg.url}/submissions/batch?${query}`, { headers: headers(cfg) });
    if (!res.ok) throw new Error(`Judge0 poll failed (HTTP ${res.status})`);
    const body = (await res.json()) as { submissions: Judge0Submission[] };
    if (body.submissions.every((s) => s.status.id > 2)) {
      const byToken = new Map(body.submissions.map((s) => [s.token, s]));
      return tokens.map((t) => toRaw(byToken.get(t)!));
    }
  }
  throw new Error('Judge0 timed out');
}
