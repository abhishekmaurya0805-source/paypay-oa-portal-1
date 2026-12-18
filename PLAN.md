# PayPay OA Knowledge Portal — Plan

## Context
The user wants a research-backed, searchable interview-prep portal for publicly reported PayPay Online Assessment problems: a research DB, a normalized question catalog, Java 21/25 solutions with tests, a Next.js portal, CI, Vercel deploy, a content pipeline, and analysis docs. They said to produce PLAN.md first and not start implementation until it is complete.

Environment found: `/Users/ts-abhishek.maurya/Abhi` is not a git repo and holds personal files (resume PDFs, `resume.html`, `Project/`). Node v26.8.1, Java 21.0.4, Maven 3.9.16 are installed. Java 25 is not installed.

## Decisions (defaults, flagged for the user)
- **Project root:** `/Users/ts-abhishek.maurya/Abhi/paypay-oa-portal/`. This keeps the repo separate from the resumes and makes `git init` safe. The prompt says "current working directory", so the alternative is the Abhi root itself.
- **Backend:** none. The portal is fully static, with client-side search and no Spring Boot. The `backend/` folder holds the Maven Java solutions module, which is what `mvn test` runs.
- **Java 25:** an optional Maven profile `-Pjava25`, enabled only if a JDK 25 is present. Java 21 is the primary target. Java 25 variants are written only where its features actually help, such as unnamed variables (`_`) and flexible constructor bodies. CI uses a matrix with `continue-on-error` for 25.
- **Honesty rule:** every catalog entry carries a `confidence` field and a `verified` flag. Nothing is presented as an official PayPay question. Problems that are only "strong candidate equivalents" (LeetCode-style analogues) are labeled `inferred`, and ones with direct candidate reports are labeled `reported`.

## Phase 0 — PLAN.md (the only thing done before approval)
Write `paypay-oa-portal/PLAN.md` and `STATUS.md` from the sections below, then stop for review.

## Research strategy
- Tools: WebSearch/WebFetch (or delegated general-purpose agents run in parallel, one per source family) against public pages only.
- Source families, each with a query list:
  1. Glassdoor and Blind interview reviews.
  2. LeetCode Discuss, including the "Interview Experience" board with PayPay tags.
  3. GeeksforGeeks interview experiences.
  4. Reddit (r/cscareerquestions, r/leetcode, r/japanlife, r/developersIndia).
  5. GitHub repos, gists and READMEs.
  6. Medium, dev.to and personal blogs.
  7. Japanese sources (Qiita, Zenn, note.com, Wantedly): "PayPay コーディングテスト", "PayPay webテスト", "PayPay 選考 体験談".
  8. PayPay's own public careers and engineering blog (for process, not questions).
- Per source, write one record to `research/sources/` and the raw excerpt, paraphrased and not copied wholesale, to `research/raw-findings/`.
- Reliability score (1–5) based on: first-person account (+), date within 3 years (+), specific details (+), corroborated elsewhere (+), SEO-spam or aggregator (−).
- If a source is login- or paywall-blocked, log it as `blocked` in `research/references/` and skip it. No bypasses.
- Expect sparse data. Public PayPay-specific OA detail is likely thin, so the plan accepts clustering reported topics into canonical problems plus clearly-labeled analogues.

## Normalization strategy
1. Raw findings go to processed findings: one problem statement per finding, with topics extracted.
2. Cluster by topic plus a core-operation signature, then by fuzzy title and description similarity (`scripts/cluster.mjs`, using MiniSearch/Fuse). A human-style pass confirms the merges.
3. Merge variants into one `PP-NNN` entry, with `aliases`, `variations`, `reported_sources` and a `confidence` score.
4. Frequency is computed from the count of independent sources. Buckets are High (≥3), Medium (2) and Low (1).
5. Validate against `data/schema/question.schema.json` (JSON Schema, run in `npm run validate`).

## Architecture
```
research/ (sources, raw-findings, processed-findings, references, paypay-question-catalog.json)
        │  scripts/build-content.mjs
        ▼
data/questions/PP-001.json   backend/ (Maven: solutions + JUnit5)
        │                         │ scripts/extract-code.mjs (embeds Java source into content)
        ▼                         ▼
frontend/content/generated/ (markdown + json + search-index.json)
        ▼
Next.js 15 static export → Vercel
```
- Search is client-side. MiniSearch builds a prebuilt index at build time, which is loaded lazily on the client. It covers full text, topics, tags and difficulty.
- Pages are statically generated (`generateStaticParams`). Syntax highlighting uses Shiki at build time. Dark mode uses `next-themes`. The copy-code button is a small client component. Related problems are computed in the pipeline from shared topics and aliases.

## Folder structure
```
paypay-oa-portal/
  PLAN.md STATUS.md README.md vercel.json
  research/{sources,raw-findings,processed-findings,references}/ + paypay-question-catalog.json
  analysis/{paypay-patterns.md,paypay-study-roadmap.md}
  data/{schema/,questions/}
  docs/{deployment.md,legal.md,methodology.md}
  frontend/   (Next.js 15, TS, Tailwind, shadcn/ui, Vitest, ESLint)
  backend/    (Maven, Java 21, src/main/java/.../ppNNN/, src/test/java, profile java25)
  scripts/    (cluster.mjs, validate.mjs, build-content.mjs, extract-code.mjs)
  tests/      (pipeline tests)
  .github/workflows/{ci.yml,deploy-check.yml}
```

## Technology choices
- Next.js 15 (App Router), React 19, TypeScript, Tailwind, shadcn/ui, MiniSearch (chosen over Fuse.js for better full-text relevance and index serialization), Shiki, next-themes.
- Tests: Vitest for the frontend and pipeline (`npm test`), JUnit 5 for Java (`mvn test`), ESLint (`npm run lint`).
- Root `package.json` scripts delegate to `frontend/`, so `npm install && npm run dev`, and `npm run build && npm run start`, work from the root.
- Java: records, sealed types and immutability where natural. Streams only where they improve readability. Each solution package has a brute-force version and an optimal version, with tests that cross-check them.

## Solution template (per question)
Description, constraints, brute force, optimized approach, complexity, edge cases, dry run, interview discussion, alternatives, Java 21 code, optional Java 25 code, JUnit tests. These live as markdown sections in the JSON/markdown content. Code is pulled from the real tested sources, so the docs and code can't drift.

## Deployment strategy
- GitHub Actions `ci.yml`: jobs for `lint`, `test` (npm test and mvn test), and `build` (Node 22 and JDK 21, cached). The Java 25 job is allowed to fail.
- Vercel: `vercel.json` with root-directory `frontend`, framework `nextjs`, and the build command running the content pipeline first. `docs/deployment.md` covers both CLI and Git-import flows. Actually deploying needs the user's Vercel account, so that step is left to the user.

## Risks
- Sparse or unreliable public data, which gets surfaced through confidence labels.
- Rate limiting or blocked pages, handled by logging them and moving on.
- Java 25 isn't installed locally, so it stays optional.
- Scope is large, so work is staged with commits after each milestone.
- Scraping site-terms issues: use WebFetch on single pages only, no bulk crawling.

## Legal/compliance
Public pages only. Candidate reports are paraphrased, with a source link and attribution rather than reproduced. There are no leaked or proprietary assessments, no paywall or login circumvention, and no real PayPay branding or logos. A disclaimer on every page says the content is unofficial and unaffiliated. `docs/legal.md` documents the takedown and removal process.

## Estimated timeline
| Step | Effort |
|---|---|
| Plan and scaffolding | 0.5 day |
| Research (parallel agents) | 1–2 days |
| Catalog and normalization | 1 day |
| Solutions and tests (about 15–25 problems) | 3–4 days |
| Portal | 2 days |
| Pipeline, CI, Vercel | 1 day |
| Analysis docs and QA | 1 day |

## Execution order (after approval)
1. Create the project dir, `git init`, and write PLAN.md and STATUS.md.
2. Research, in parallel agents per source family, then the catalog and normalization. Commit.
3. Solutions and tests (`mvn test` green). Commit.
4. Portal and pipeline (`npm test`, `npm run lint`, `npm run build` green). Commit.
5. CI workflow, `vercel.json`, docs, analysis files. Final quality gates: dedupe, cross-reference, confidence ranking. Commit.

## Verification
- `mvn test` in `backend/`.
- `npm test`, `npm run lint` and `npm run build` at the root.
- `npm run dev` and `npm run start`, checked in a browser: search, filters, a detail page, dark mode, copy button, mobile width.
- `npm run validate` confirms every catalog entry matches the schema.
- Spot-check that every `reported` entry has at least one live source URL.
