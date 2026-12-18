import { PRELUDE } from './prelude';

/** Number of lines placed before the user's code (used to fix compiler line numbers). */
const HEADER_LINES = 1;

/** Builds one Main.java: user code + helper class + a Main that runs the harness on stdin. */
export function assemble(userCode: string, harness: string): string {
  return [
    'import java.util.*;',
    userCode,
    '',
    PRELUDE,
    '',
    'public class Main {',
    '    public static void main(String[] args) throws Exception {',
    '        Scanner in = new Scanner(System.in);',
    harness,
    '    }',
    '}',
    '',
  ].join('\n');
}

/** Makes "Main.java:12: error" point at the line the user sees in the editor. */
export function fixLineNumbers(compilerOutput: string): string {
  return compilerOutput.replace(/Main\.java:(\d+)/g, (_, n: string) => `Solution.java:${Math.max(1, Number(n) - HEADER_LINES)}`);
}
