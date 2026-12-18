# OA Knowledge Portal (unofficial)

Searchable interview-prep portal with tested Java 21 solutions for common online-assessment problems.

**Important:** public research found no verifiable candidate-reported PayPay questions. All 11 problems are labeled `inferred`. Not affiliated with PayPay. See `research/references/research-log.md`.

## Run
```
npm install
npm run dev                      # dev server
npm run build && npm run start   # production
npm test && npm run lint         # JS tests + lint
cd backend && mvn test           # Java tests
```
## Layout
`data/questions` (source of truth) -> `scripts/build-content.mjs` -> `frontend/content/generated` + `research/paypay-question-catalog.json`.
`backend/` Maven module (Java 21, JUnit 5). `analysis/` guides. `docs/` deployment, legal, methodology.

## Add a problem
Add `backend/.../XYZ.java` and a test method in `SolutionsTest`, add `data/questions/PP-0NN.json`, run `npm run validate`.

## Notes
- Java 25: optional profile `mvn -Pjava25 test` (needs JDK 25; not tested here). No Java 25-specific variants were written.
- UI uses hand-written Tailwind components rather than the shadcn CLI.
- Search uses MiniSearch (client-side index).
