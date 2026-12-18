import { readFileSync, readdirSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';

export const ROOT = join(dirname(fileURLToPath(import.meta.url)), '..');
export const JAVA_MAIN = join(ROOT, 'backend/src/main/java/com/example/ppoa');
export const JAVA_TEST_DIR = join(ROOT, 'backend/src/test/java/com/example/ppoa');

/** Concatenated source of every *Test.java file, so test methods can live in several classes. */
export function readAllTests() {
  return readdirSync(JAVA_TEST_DIR)
    .filter((f) => f.endsWith('Test.java'))
    .sort()
    .map((f) => readFileSync(join(JAVA_TEST_DIR, f), 'utf8'))
    .join('\n');
}

export function loadQuestions(dir = join(ROOT, 'data/questions')) {
  return readdirSync(dir)
    .filter((f) => /^PP-\d{3}\.json$/.test(f))
    .sort()
    .map((f) => JSON.parse(readFileSync(join(dir, f), 'utf8')));
}

/** Returns the source of a @Test method (annotation through closing brace) by brace matching. */
export function extractTestMethod(source, name) {
  const sig = source.indexOf(`void ${name}(`);
  if (sig < 0) throw new Error(`test method not found: ${name}`);
  const start = source.lastIndexOf('@Test', sig);
  const open = source.indexOf('{', sig);
  let depth = 0;
  for (let i = open; i < source.length; i++) {
    if (source[i] === '{') depth++;
    else if (source[i] === '}' && --depth === 0) return source.slice(start, i + 1);
  }
  throw new Error(`unbalanced braces in ${name}`);
}

export function toMarkdown(q) {
  const list = (a) => a.map((x) => `- ${x}`).join('\n') || '- none';
  return `# ${q.id}: ${q.title}

**Difficulty:** ${q.difficulty} | **Topics:** ${q.topics.join(', ')} | **Basis:** ${q.basis} | **Confidence:** ${q.confidence}

> ${q.source_note ?? ''}
${q.collection ? `\n**Collection:** ${q.collection}\n` : ''}

## Description
${q.description}

## Constraints
${list(q.constraints)}

## Thought process
${(q.thoughtProcess ?? []).map((x, i) => `${i + 1}. ${x}`).join('\n') || '- n/a'}

## Brute force
${q.bruteForce}

## Optimized approach
${q.optimized}

## Complexity
Time ${q.complexity.time}, space ${q.complexity.space}

## Edge cases
${list(q.edgeCases)}

## Dry run
${q.dryRun}

## Interview discussion
${q.interview}

## Alternatives
${list(q.alternatives)}

## Variations
${list(q.variations)}

## Java 21 solution
\`\`\`java
${q.javaCode}
\`\`\`

## Unit test
\`\`\`java
${q.javaTest}
\`\`\`
`;
}
