import { readFileSync } from 'node:fs';
import { join } from 'node:path';
import Ajv from 'ajv';
import { ROOT, loadQuestions, JAVA_MAIN, readAllTests } from './lib.mjs';

const schema = JSON.parse(readFileSync(join(ROOT, 'data/schema/question.schema.json'), 'utf8'));
const validate = new Ajv({ allErrors: true }).compile(schema);
const questions = loadQuestions();
const ids = new Set(questions.map((q) => q.id));
const testSrc = readAllTests();
let errors = 0;
const fail = (id, msg) => { console.error(`${id}: ${msg}`); errors++; };

for (const q of questions) {
  if (!validate(q)) fail(q.id, JSON.stringify(validate.errors));
  for (const r of q.related ?? []) if (!ids.has(r)) fail(q.id, `unknown related id ${r}`);
  try { readFileSync(join(JAVA_MAIN, q.javaFile), 'utf8'); } catch { fail(q.id, `missing ${q.javaFile}`); }
  if (!testSrc.includes(`void ${q.testMethod}(`)) fail(q.id, `missing test ${q.testMethod}`);
  if (q.basis === 'reported' && q.reported_sources.length === 0) fail(q.id, 'reported entry without source URL');
}
if (new Set(questions.map((q) => q.title.toLowerCase())).size !== questions.length) fail('catalog', 'duplicate titles');
if (errors) process.exit(1);
console.log(`validated ${questions.length} questions`);
