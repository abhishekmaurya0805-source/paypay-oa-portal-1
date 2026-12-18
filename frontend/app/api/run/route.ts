import { NextResponse } from 'next/server';
import { getQuestion } from '@/lib/data';
import { assemble } from '@/lib/runner/assemble';
import { summarize } from '@/lib/runner/evaluate';
import { execute, pickBackend } from '@/lib/runner/execute';

export const runtime = 'nodejs';
export const dynamic = 'force-dynamic';

const MAX_CODE_CHARS = 20_000;
const WINDOW_MS = 60_000;
const MAX_REQUESTS_PER_WINDOW = 20;
const hits = new Map<string, number[]>();

/** Very small in-memory limiter. On serverless it is per instance, so also rely on the judge's own limits. */
function rateLimited(ip: string): boolean {
  const now = Date.now();
  const recent = (hits.get(ip) ?? []).filter((t) => now - t < WINDOW_MS);
  recent.push(now);
  hits.set(ip, recent);
  if (hits.size > 5000) hits.clear();
  return recent.length > MAX_REQUESTS_PER_WINDOW;
}

export async function POST(request: Request) {
  const ip = request.headers.get('x-forwarded-for')?.split(',')[0]?.trim() ?? 'unknown';
  if (rateLimited(ip)) return NextResponse.json({ error: 'Too many runs. Wait a minute and try again.' }, { status: 429 });

  let body: { id?: unknown; code?: unknown; mode?: unknown };
  try {
    body = await request.json();
  } catch {
    return NextResponse.json({ error: 'Invalid JSON body.' }, { status: 400 });
  }
  const { id, code, mode } = body;
  if (typeof id !== 'string' || typeof code !== 'string' || (mode !== 'run' && mode !== 'submit')) {
    return NextResponse.json({ error: 'Expected { id, code, mode: "run" | "submit" }.' }, { status: 400 });
  }
  if (code.length > MAX_CODE_CHARS) {
    return NextResponse.json({ error: `Code is too long (max ${MAX_CODE_CHARS} characters).` }, { status: 413 });
  }
  const runner = getQuestion(id)?.runner;
  if (!runner) return NextResponse.json({ error: 'This problem has no runnable tests yet.' }, { status: 404 });

  const backend = pickBackend();
  if (!backend) {
    return NextResponse.json(
      { error: 'No code runner is configured. Set JUDGE0_URL (and JUDGE0_API_KEY), or RUNNER=local for local development.' },
      { status: 503 },
    );
  }

  const tests = mode === 'run' ? runner.tests.filter((t) => !t.hidden) : runner.tests;
  try {
    const runs = await execute(backend, assemble(code, runner.harness), tests.map((t) => t.input.endsWith('\n') ? t.input : `${t.input}\n`));
    return NextResponse.json(summarize(tests, runs));
  } catch (e) {
    return NextResponse.json({ error: e instanceof Error ? e.message : 'Runner failed.' }, { status: 502 });
  }
}
