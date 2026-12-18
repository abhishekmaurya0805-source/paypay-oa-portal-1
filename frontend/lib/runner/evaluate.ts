import { RESULT_MARKER } from './prelude';
import { fixLineNumbers } from './assemble';
import type { CaseResult, RawRun, RunnerTest, RunResponse, Verdict } from './types';

const MAX_TEXT = 2000;
const clip = (s: string) => (s.length > MAX_TEXT ? `${s.slice(0, MAX_TEXT)}\n...(truncated)` : s);

/** Splits stdout into the harness result line and anything the user printed. */
export function parseStdout(stdout: string): { actual: string | null; userOut: string } {
  let actual: string | null = null;
  const userLines: string[] = [];
  for (const line of stdout.split('\n')) {
    if (line.startsWith(RESULT_MARKER)) actual = line.slice(RESULT_MARKER.length).trim();
    else userLines.push(line);
  }
  return { actual, userOut: userLines.join('\n').trim() };
}

function judge(test: RunnerTest, run: RawRun, index: number): CaseResult {
  const hidden = Boolean(test.hidden);
  const base: CaseResult = { index, hidden, verdict: 'error', timeMs: run.timeMs };
  const { actual, userOut } = parseStdout(run.stdout);

  let verdict: Verdict;
  if (run.status === 'time_limit') verdict = 'time_limit';
  else if (run.status === 'runtime_error') verdict = 'runtime_error';
  else if (run.status === 'compile_error') verdict = 'compile_error';
  else if (run.status === 'error') verdict = 'error';
  else verdict = actual !== null && actual === test.expected.trim() ? 'accepted' : 'wrong_answer';

  const result: CaseResult = { ...base, verdict };
  if (!hidden) {
    result.input = test.input;
    result.expected = test.expected;
    result.actual = actual ?? undefined;
    if (userOut) result.stdout = clip(userOut);
    if (run.stderr) result.stderr = clip(run.stderr);
  }
  return result;
}

const SEVERITY: Verdict[] = ['compile_error', 'runtime_error', 'time_limit', 'wrong_answer', 'error', 'accepted'];

export function summarize(tests: RunnerTest[], runs: RawRun[]): RunResponse {
  if (runs.some((r) => r.status === 'compile_error')) {
    const out = runs.find((r) => r.status === 'compile_error')!.compileOutput;
    return { verdict: 'compile_error', passed: 0, total: tests.length, compileError: clip(fixLineNumbers(out)), cases: [] };
  }
  const cases = tests.map((t, i) => judge(t, runs[i], i));
  const passed = cases.filter((c) => c.verdict === 'accepted').length;
  const verdict = SEVERITY.find((v) => cases.some((c) => c.verdict === v)) ?? 'accepted';
  return { verdict, passed, total: tests.length, cases };
}
