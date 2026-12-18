# Deployment

## Local
```
npm install
npm run dev            # http://localhost:3000
npm run build && npm run start
```
`npm run dev` and `npm run build` regenerate `frontend/content/generated/` from `data/questions` and the Java sources.

## GitHub
Push to GitHub. `.github/workflows/ci.yml` runs lint, JS tests, build, and `mvn test` on Java 21 (Java 25 is informational).

## Vercel
1. Import the repository in Vercel. Leave the Root Directory as the repo root (the build needs `scripts/` and `backend/`).
2. `vercel.json` sets the framework, `npm ci`, `npm run build`, and output `frontend/.next`.
3. Or from the CLI: `npx vercel` then `npx vercel --prod`.

Requires your own Vercel account; nothing has been deployed from this repo.

## Maven behind a corporate proxy
If Maven fails with a PKIX/TLS error, import your proxy CA into the JDK trust store. Do not disable certificate checks.

## Code runner (Run / Submit on problem pages)
Problems with a `runner` block in `data/questions/PP-xxx.json` show an editor with Run (sample tests) and Submit (all tests).
User code is never executed by the Next.js server in production; it is sent to a Judge0 server.

| Env var | Meaning |
|---|---|
| `JUDGE0_URL` | Base URL of a Judge0 server (self-hosted or RapidAPI). Required for production. |
| `JUDGE0_API_KEY` | Optional. Sent as `X-Auth-Token`, or as the RapidAPI key when the URL contains `rapidapi`. |
| `JUDGE0_LANGUAGE_ID` | Id of the Java language on your Judge0 server. Default `62` (Java 13 in stock Judge0). **Set this to a Java 25 language to run Java 25** (see below). |
| `RUNNER=local` | Development only. Compiles and runs with a local JDK. **Not a sandbox**; ignored when `NODE_ENV=production`. |
| `RUNNER_JAVA_HOME` | Local runner only: JDK home to use (falls back to `JAVA_HOME`, then `PATH`). |
| `RUNNER_JAVA_RELEASE` | Local runner only: `javac --release N`. Unset = the JDK's own level. |

Local try-out: `RUNNER=local npm run dev`.

Adding a runnable problem: add a `runner` object (`starterCode`, `harness`, `referenceSolution`, `tests`) to the question JSON.
Each test's `input` is one JSON-like argument per line; `expected` is what the harness prints via `JIO.result(...)`.
`npm test` compiles the reference solution and runs every test with your JDK, and checks the starter code does not already pass.
Hidden tests (`"hidden": true`) are never sent to the browser, but they are in this repository.

### Java 25
The harness and every reference solution compile on Java 13 through Java 25, so the same problems work on any JDK.
User code can use anything the runner's JDK supports (records, sealed types, pattern-matching `switch`, `List.getLast()`, text blocks, `_`, `IO.println`).

- Local: `RUNNER=local RUNNER_JAVA_HOME=$(/usr/libexec/java_home -v 25) npm run dev`
- Judge0: stock Judge0 CE ships Java 13 only. To run Java 25, install a JDK 25 in the Judge0 image (for example `/usr/local/openjdk25`), add a language
  whose compile command is `/usr/local/openjdk25/bin/javac %s Main.java` and run command `/usr/local/openjdk25/bin/java Main` with source file `Main.java`,
  then set `JUDGE0_LANGUAGE_ID` to its id. (This Judge0 setup has not been tested from this repository.)
- `npm test` checks every reference solution on a JDK 25 when one is found (`JAVA25_HOME`, or macOS `java_home -v 25`), plus a test with modern Java 25 syntax.

### Editor suggestions
The editor suggests Java as you type: members after a dot (it follows declared types, generics, `var`, method parameters and chained calls such as
`map.get(k).add(...)`), static helpers (`Math.`, `Arrays.`, `Collections.`, `Integer.`, `System.out.`), snippets (`fori`, `foreach`, `sout`, `record`,
`newmap`, ...), keywords and your own variables. It is a lightweight model in `frontend/lib/editor/`, not a full Java language server, so it cannot
know types it has not been told about (your own classes, lambda parameters).
