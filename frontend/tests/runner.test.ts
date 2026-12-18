import { spawnSync } from 'node:child_process';
import { describe, expect, it } from 'vitest';
import { readFileSync, readdirSync } from 'node:fs';
import { join } from 'node:path';
import type { Question } from '../lib/types';
import { assemble } from '../lib/runner/assemble';
import { parseStdout, summarize } from '../lib/runner/evaluate';
import { runLocal } from '../lib/runner/local';
import { pickBackend } from '../lib/runner/execute';

const hasJavac = spawnSync('javac', ['-version']).status === 0;

/** Finds a JDK 25 for the "Java 25" checks: JAVA25_HOME, or macOS java_home. Returns null if none is installed. */
function findJdk25(): string | null {
  const candidates = [process.env.JAVA25_HOME];
  const mac = spawnSync('/usr/libexec/java_home', ['-v', '25']);
  if (mac.status === 0) candidates.push(String(mac.stdout).trim());
  for (const home of candidates) {
    if (!home) continue;
    const v = spawnSync(join(home, 'bin', 'javac'), ['-version']);
    if (v.status === 0 && /\b25\b/.test(String(v.stdout) + String(v.stderr))) return home;
  }
  return null;
}
const jdk25 = findJdk25();
const OLDEST_RELEASE = 13; // the default Java in Judge0; harness and reference solutions must still compile on it
// Read the source JSON directly so the test never depends on generated content.
const QUESTIONS_DIR = join(__dirname, '../../data/questions');
const onlyIds = process.env.RUNNER_IDS?.split(',').map((x) => x.trim()).filter(Boolean);
const runnable = readdirSync(QUESTIONS_DIR)
  .filter((f) => /^PP-\d{3}\.json$/.test(f))
  .map((f) => JSON.parse(readFileSync(join(QUESTIONS_DIR, f), 'utf8')) as Question)
  .filter((q) => q.runner && (!onlyIds || onlyIds.includes(q.id)));

describe('runner evaluation (no JDK needed)', () => {
  it('splits the harness result from user output', () => {
    expect(parseStdout('debug\n@@RESULT@@[1,2]\nmore')).toEqual({ actual: '[1,2]', userOut: 'debug\nmore' });
    expect(parseStdout('nothing').actual).toBeNull();
  });

  it('hides input and expected for hidden tests', () => {
    const tests = [{ input: '1', expected: '2', hidden: true }];
    const res = summarize(tests, [{ status: 'ok', stdout: '@@RESULT@@3\n', stderr: '', compileOutput: '', timeMs: 1 }]);
    expect(res.verdict).toBe('wrong_answer');
    expect(res.cases[0]).not.toHaveProperty('input');
    expect(res.cases[0]).not.toHaveProperty('expected');
  });

  it('maps compile errors to the editor line numbers', () => {
    const out = 'Main.java:3: error: boom';
    const res = summarize([{ input: '', expected: '' }], [{ status: 'compile_error', stdout: '', stderr: '', compileOutput: out, timeMs: null }]);
    expect(res.compileError).toContain('Solution.java:2');
  });

  it('refuses the local runner in production', () => {
    expect(pickBackend({ RUNNER: 'local', NODE_ENV: 'production' } as unknown as NodeJS.ProcessEnv)).toBeNull();
    expect(pickBackend({ RUNNER: 'local', NODE_ENV: 'development' } as unknown as NodeJS.ProcessEnv)).toBe('local');
    expect(pickBackend({ JUDGE0_URL: 'http://x' } as unknown as NodeJS.ProcessEnv)).toBe('judge0');
  });
});

describe.skipIf(!hasJavac)('runnable problems (needs a JDK)', () => {
  it('has runnable problems', () => expect(runnable.length).toBeGreaterThan(0));

  for (const q of runnable) {
    const runner = q.runner!;

    it(`${q.id}: has visible and hidden tests`, () => {
      expect(runner.tests.filter((t) => !t.hidden).length).toBeGreaterThanOrEqual(2);
      expect(runner.tests.filter((t) => t.hidden).length).toBeGreaterThanOrEqual(2);
    });

    it(`${q.id}: reference solution passes every test`, async () => {
      const runs = await runLocal(assemble(runner.referenceSolution, runner.harness), runner.tests.map((t) => `${t.input}\n`), { release: OLDEST_RELEASE });
      const res = summarize(runner.tests, runs);
      expect(res.compileError).toBeUndefined();
      const failing = res.cases.filter((c) => c.verdict !== 'accepted').map((c) => `${c.index}:${c.verdict}`);
      expect(failing).toEqual([]);
    }, 60_000);

    it(`${q.id}: starter code compiles but does not already pass everything`, async () => {
      const runs = await runLocal(assemble(runner.starterCode, runner.harness), runner.tests.map((t) => `${t.input}\n`), { release: OLDEST_RELEASE });
      const res = summarize(runner.tests, runs);
      expect(res.verdict).not.toBe('compile_error');
      expect(res.verdict).not.toBe('accepted');
    }, 60_000);
  }
});

describe.skipIf(!jdk25)('Java 25', () => {
  const options = { javaHome: jdk25 ?? undefined, release: 25 };

  for (const q of runnable) {
    const runner = q.runner!;
    it(`${q.id}: reference solution passes every test on Java 25`, async () => {
      const runs = await runLocal(assemble(runner.referenceSolution, runner.harness), runner.tests.map((t) => `${t.input}\n`), options);
      const res = summarize(runner.tests, runs);
      expect(res.compileError).toBeUndefined();
      expect(res.cases.filter((c) => c.verdict !== 'accepted').map((c) => `${c.index}:${c.verdict}`)).toEqual([]);
    }, 60_000);
  }

  it('accepts modern Java 25 syntax in user code', async () => {
    const modern = `class Solution {
    sealed interface Shape permits Pair {}
    record Pair(int first, int second) implements Shape {}

    public int[] twoSum(int[] nums, int target) {
        var seen = new HashMap<Integer, Integer>();
        for (int i = 0; i < nums.length; i++) {
            var need = target - nums[i];
            if (seen.get(need) instanceof Integer j) {
                Shape shape = new Pair(j, i);
                return switch (shape) {
                    case Pair(int a, int b) -> new int[] {a, b};
                };
            }
            seen.put(nums[i], i);
        }
        var list = new ArrayList<Integer>(List.of(1, 2));
        var last = list.getLast(); // Java 21
        String block = \"\"\"
            text block
            \"\"\"; // Java 15
        for (var _ : list) { } // unnamed variable, Java 22
        return new int[] {last, block.length()};
    }
}
`;
    const pilot = (JSON.parse(readFileSync(join(QUESTIONS_DIR, 'PP-001.json'), 'utf8')) as Question).runner!; // independent of RUNNER_IDS
    const runs = await runLocal(assemble(modern, pilot.harness), ['[2,7,11,15]\n9\n'], options);
    const res = summarize([{ input: '', expected: '[0,1]' }], runs);
    expect(res.compileError).toBeUndefined();
    expect(res.verdict).toBe('accepted');
  }, 60_000);
});
