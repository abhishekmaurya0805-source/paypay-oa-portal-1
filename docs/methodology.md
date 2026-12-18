# Methodology
1. Research: public sources only (see research/references/research-log.md).
2. Normalize: each problem becomes `data/questions/PP-NNN.json` validated by `data/schema/question.schema.json`.
3. Generate: `scripts/build-content.mjs` embeds the real, tested Java source and the matching JUnit method, writes markdown, `frontend/content/generated/questions.json`, and `research/paypay-question-catalog.json`.
4. Portal: Next.js statically renders pages; MiniSearch builds its index in the browser.
Entries are labeled `reported` (has candidate-report URLs) or `inferred` (plausible equivalent). All current entries are inferred.
