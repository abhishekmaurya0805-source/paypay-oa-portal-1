import { describe, it, expect } from 'vitest';
import { readFileSync } from 'node:fs';
import { loadQuestions, extractTestMethod, toMarkdown, readAllTests } from '../scripts/lib.mjs';

describe('content pipeline', () => {
  const questions = loadQuestions();
  const src = readAllTests();

  it('loads unique, ordered ids', () => {
    const ids = questions.map((q) => q.id);
    expect(new Set(ids).size).toBe(ids.length);
    expect([...ids].sort()).toEqual(ids);
  });

  it('never claims verification for inferred entries', () => {
    for (const q of questions) {
      if (q.basis === 'inferred') {
        expect(q.verified).toBe(false);
        expect(q.reported_sources).toEqual([]);
      }
    }
  });

  it('extracts a balanced test method for every question', () => {
    for (const q of questions) {
      const m = extractTestMethod(src, q.testMethod);
      expect(m.startsWith('@Test')).toBe(true);
      expect(m.trimEnd().endsWith('}')).toBe(true);
    }
  });

  it('throws on unknown test method', () => {
    expect(() => extractTestMethod(src, 'nope')).toThrow();
  });

  it('renders markdown with core sections', () => {
    const md = toMarkdown({ ...questions[0], javaCode: 'class A {}', javaTest: '@Test void t() {}' });
    expect(md).toContain('## Optimized approach');
    expect(md).toContain('```java');
  });
});
