# Research log (2026-12-01)

Two research passes were run against public sources, one English, one Japanese/GitHub.
Result: **zero publicly reported PayPay OA questions were found.**

Constraints that explain this:
- The research agents had WebFetch only (no WebSearch), so individual posts could not be discovered.
- Blocked or unusable: Glassdoor (403), Blind (402 paywall), Reddit (fetch refused), DuckDuckGo (CAPTCHA/bot check), Brave (429), Google, note.com (403), GitHub code search API (401).
- No bypasses were attempted, by design (see docs/legal.md).
- Search-engine and site-search pages returned only PayPay corporate/product pages. PayPay's careers pages contain no coding-test details.

See `sources/*.json` and `references/*-blocked.md` for per-URL status.

## Consequence
All 11 catalog entries are `basis: inferred`, `verified: false`, `frequency: Unknown`. They are common OA-style problems
across the requested topic areas, not confirmed PayPay questions. Frequency and confidence cannot be computed from data we do not have.

## How to improve
Supply real candidate-report URLs (or paste excerpts you are entitled to share) into `research/raw-findings/`, set `basis: "reported"`
and fill `reported_sources` in `data/questions/PP-xxx.json`. `npm run validate` enforces that reported entries cite a source.
