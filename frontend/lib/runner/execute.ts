import { judge0Config, runJudge0 } from './judge0';
import { runLocal } from './local';
import type { RawRun } from './types';

export type Backend = 'judge0' | 'local' | null;

/** Judge0 when JUDGE0_URL is set. The unsandboxed local runner only outside production and only if RUNNER=local. */
export function pickBackend(env: NodeJS.ProcessEnv = process.env): Backend {
  if (judge0Config(env)) return 'judge0';
  if (env.RUNNER === 'local' && env.NODE_ENV !== 'production') return 'local';
  return null;
}

export async function execute(backend: Exclude<Backend, null>, source: string, stdins: string[]): Promise<RawRun[]> {
  if (backend === 'judge0') return runJudge0(judge0Config()!, source, stdins);
  return runLocal(source, stdins);
}
