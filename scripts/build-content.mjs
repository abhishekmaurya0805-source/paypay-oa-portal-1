import { readFileSync, writeFileSync, mkdirSync } from 'node:fs';
import { join } from 'node:path';
import { ROOT, loadQuestions, extractTestMethod, toMarkdown, JAVA_MAIN, readAllTests } from './lib.mjs';

const testSrc = readAllTests();
const questions = loadQuestions().map((q) => ({
  ...q,
  javaCode: readFileSync(join(JAVA_MAIN, q.javaFile), 'utf8').trimEnd(),
  javaTest: extractTestMethod(testSrc, q.testMethod),
}));

const out = join(ROOT, 'frontend/content/generated');
mkdirSync(join(out, 'markdown'), { recursive: true });
writeFileSync(join(out, 'questions.json'), JSON.stringify(questions, null, 2));
for (const q of questions) writeFileSync(join(out, 'markdown', `${q.id}.md`), toMarkdown(q));

// Research catalog: metadata only (no code), for the research/ database.
const catalog = questions.map(({ javaCode, javaTest, runner, ...meta }) => ({ ...meta, runnable: Boolean(runner) }));
writeFileSync(join(ROOT, 'research/paypay-question-catalog.json'), JSON.stringify(catalog, null, 2) + '\n');
console.log(`generated ${questions.length} questions (json, markdown, catalog)`);
