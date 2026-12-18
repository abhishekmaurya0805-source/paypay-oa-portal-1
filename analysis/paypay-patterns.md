# Pattern analysis

> **Read this first.** No publicly reported PayPay OA questions were found (see `research/references/research-log.md`).
> Nothing below is derived from candidate data, so there are no real frequency rankings. This describes the **catalog we built**
> (11 inferred problems) and common OA practice. Treat it as a study guide, not evidence of what PayPay asks.

## Catalog composition
| Difficulty | Count |
|---|---|
| Easy | 3 (PP-001, PP-009, PP-011) |
| Medium | 8 |
| Hard | 0 |

## Topic coverage in the catalog
Arrays (5), HashMap (4), BFS (2), Graphs (1), Trees (1), Dynamic Programming (1), Backtracking (1), Greedy (1), Bit Manipulation (2), System Design (1), Concurrency (1), Strings (1), Sliding Window (1), Heap (1).
Counts reflect what we chose to include, not what is asked.

## Repeated patterns across the catalog
- Hash-based lookup (PP-001, 002, 005, 007, 011).
- Traversal with a queue (PP-004, 009).
- Sort-then-sweep (PP-003) and sliding window (PP-002).
- Payment-adjacent design themes (rate limiting, caching) in PP-005 and PP-008, chosen because fintech roles plausibly care; this is an assumption.

## Suggested preparation order (by general OA value, not by PayPay probability)
1. Arrays + HashMap (PP-001, 007, 011)
2. Sliding window / intervals (PP-002, 003)
3. BFS/DFS on grids and trees (PP-004, 009)
4. DP basics (PP-006)
5. Backtracking (PP-010)
6. Design + concurrency (PP-005, 008)

## Gaps
No Hard problems, no union-find, tries, graph shortest paths, or SQL. Add them if real reports show them.
