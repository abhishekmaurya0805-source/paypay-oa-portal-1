export interface RunnerTest {
  /** Text sent to the program's stdin. One argument per line, JSON-like (e.g. [1,2,3] or "text"). */
  input: string;
  /** Expected value in the same JSON-like format the harness prints. */
  expected: string;
  /** Hidden tests only run on Submit and never reveal their input or expected value. */
  hidden?: boolean;
}

export interface Runner {
  /** Code shown in the editor when the page first opens. */
  starterCode: string;
  /** Statements placed inside main(); `in` is a Scanner on stdin. Must end with JIO.result(...). */
  harness: string;
  /** A correct solution with the same signature as starterCode. Used by tests only, never sent to the client. */
  referenceSolution: string;
  tests: RunnerTest[];
}

export type Verdict =
  | 'accepted'
  | 'wrong_answer'
  | 'runtime_error'
  | 'time_limit'
  | 'compile_error'
  | 'error';

/** What a backend returns for one program run. */
export interface RawRun {
  status: 'ok' | 'compile_error' | 'runtime_error' | 'time_limit' | 'error';
  stdout: string;
  stderr: string;
  compileOutput: string;
  timeMs: number | null;
}

export interface CaseResult {
  index: number;
  hidden: boolean;
  verdict: Verdict;
  /** Present only for visible tests. */
  input?: string;
  expected?: string;
  actual?: string;
  /** Anything the user printed themselves (not the harness result line). */
  stdout?: string;
  stderr?: string;
  timeMs?: number | null;
}

export interface RunResponse {
  verdict: Verdict;
  passed: number;
  total: number;
  compileError?: string;
  cases: CaseResult[];
}

/** The part of a runner that is safe to send to the browser. */
export interface PublicRunner {
  starterCode: string;
  visibleTests: { input: string; expected: string }[];
  hiddenCount: number;
}
