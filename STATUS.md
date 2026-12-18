# STATUS

## Completed
- PLAN.md
- Research pass (English + JP/GitHub): found no public PayPay OA reports (see research/references/research-log.md)
- Catalog of 11 inferred problems (data/questions, research/paypay-question-catalog.json)
- Java 21 solutions + 12 JUnit tests (`mvn test` passes)
- Content pipeline (validate + build-content), 5 pipeline tests
- Next.js 15 portal: search, filters, detail pages, dark mode, copy button, related problems
- CI workflow, vercel.json, docs, analysis files

## Todo
- Obtain real candidate reports (needs working web search or user-supplied URLs), then re-rank
- Java 25 variants (JDK 25 not installed)

## Blocked
- Real research: Glassdoor/Blind/Reddit blocked, no search tool available to agents
- Vercel deployment: needs user's account

## Known issues
- `npm audit`: 5 vulnerabilities in dev tooling (vitest/tinypool, postcss); not force-fixed
- Local Maven needed `-o -Daether.enhancedLocalRepository.trackingFilename=none` due to a TLS trust failure reaching Maven Central
