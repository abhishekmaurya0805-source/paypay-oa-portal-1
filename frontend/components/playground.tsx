'use client';
import dynamic from 'next/dynamic';
import { useTheme } from 'next-themes';
import { useEffect, useState } from 'react';
import { registerJavaSuggestions } from '@/lib/editor/register';
import type { CaseResult, PublicRunner, RunResponse, Verdict } from '@/lib/runner/types';

const Editor = dynamic(() => import('@monaco-editor/react'), {
  ssr: false,
  loading: () => <div className="flex h-80 items-center justify-center text-sm text-zinc-500">Loading editor...</div>,
});

const VERDICT_LABEL: Record<Verdict, string> = {
  accepted: 'Accepted',
  wrong_answer: 'Wrong answer',
  runtime_error: 'Runtime error',
  time_limit: 'Time limit exceeded',
  compile_error: 'Compilation error',
  error: 'Runner error',
};

const badge = (ok: boolean) =>
  `rounded px-2 py-0.5 text-xs font-medium ${ok ? 'bg-emerald-100 text-emerald-900 dark:bg-emerald-900/40 dark:text-emerald-200' : 'bg-red-100 text-red-900 dark:bg-red-900/40 dark:text-red-200'}`;

const button =
  'rounded-md border border-zinc-300 px-3 py-1.5 text-sm hover:bg-zinc-100 disabled:opacity-50 dark:border-zinc-700 dark:hover:bg-zinc-800';

function Pre({ label, text }: { label: string; text: string }) {
  return (
    <div>
      <div className="text-xs text-zinc-500">{label}</div>
      <pre className="overflow-x-auto rounded bg-zinc-100 p-2 text-xs dark:bg-zinc-900">{text}</pre>
    </div>
  );
}

function Case({ c, label }: { c: CaseResult; label: string }) {
  const ok = c.verdict === 'accepted';
  return (
    <li className="space-y-2 rounded-lg border border-zinc-200 p-3 dark:border-zinc-800">
      <div className="flex items-center justify-between text-sm">
        <span>{label}</span>
        <span className="flex items-center gap-2">
          {c.timeMs != null && <span className="text-xs text-zinc-500">{c.timeMs} ms</span>}
          <span className={badge(ok)}>{ok ? 'Passed' : VERDICT_LABEL[c.verdict]}</span>
        </span>
      </div>
      {!c.hidden && !ok && (
        <div className="space-y-2">
          {c.input !== undefined && <Pre label="Input" text={c.input} />}
          {c.expected !== undefined && <Pre label="Expected" text={c.expected} />}
          <Pre label="Your output" text={c.actual ?? '(no result printed)'} />
        </div>
      )}
      {!c.hidden && c.stdout && <Pre label="Your console output" text={c.stdout} />}
      {!c.hidden && c.stderr && <Pre label="Errors" text={c.stderr} />}
      {c.hidden && !ok && <p className="text-xs text-zinc-500">Details of hidden tests are not shown.</p>}
    </li>
  );
}

export function Playground({ id, runner }: { id: string; runner: PublicRunner }) {
  const { resolvedTheme } = useTheme();
  const storageKey = `oa-code:${id}`;
  const [code, setCode] = useState(runner.starterCode);
  const [loaded, setLoaded] = useState(false);
  const [busy, setBusy] = useState<'run' | 'submit' | null>(null);
  const [result, setResult] = useState<(RunResponse & { mode: 'run' | 'submit' }) | null>(null);
  const [error, setError] = useState<string | null>(null);

  // Restore the user's draft after mount so server and client HTML match.
  useEffect(() => {
    const saved = localStorage.getItem(storageKey);
    if (saved) setCode(saved);
    setLoaded(true);
  }, [storageKey]);
  useEffect(() => {
    if (loaded) localStorage.setItem(storageKey, code);
  }, [code, loaded, storageKey]);

  async function send(mode: 'run' | 'submit') {
    setBusy(mode);
    setError(null);
    try {
      const res = await fetch('/api/run', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ id, code, mode }),
      });
      const body = await res.json();
      if (!res.ok) {
        setResult(null);
        setError(body.error ?? 'Something went wrong.');
      } else {
        setResult({ ...body, mode });
      }
    } catch {
      setResult(null);
      setError('Could not reach the runner. Check your connection and try again.');
    } finally {
      setBusy(null);
    }
  }

  const visibleCount = runner.visibleTests.length;
  return (
    <div className="space-y-3">
      <div className="overflow-hidden rounded-lg border border-zinc-200 dark:border-zinc-800">
        <Editor
          height="22rem"
          language="java"
          theme={resolvedTheme === 'dark' ? 'vs-dark' : 'light'}
          beforeMount={registerJavaSuggestions}
          value={code}
          onChange={(v) => setCode(v ?? '')}
          options={{
            minimap: { enabled: false },
            fontSize: 13,
            scrollBeyondLastLine: false,
            tabSize: 4,
            automaticLayout: true,
            quickSuggestions: { other: true, comments: false, strings: false },
            suggestOnTriggerCharacters: true,
            snippetSuggestions: 'top',
            wordBasedSuggestions: 'off',
            tabCompletion: 'on',
            acceptSuggestionOnEnter: 'on',
            parameterHints: { enabled: true },
            autoClosingBrackets: 'always',
            autoIndent: 'full',
            formatOnType: true,
            bracketPairColorization: { enabled: true },
          }}
        />
      </div>
      <div className="flex flex-wrap items-center gap-2">
        <button type="button" className={button} disabled={busy !== null} onClick={() => send('run')}>
          {busy === 'run' ? 'Running...' : `Run (${visibleCount} sample tests)`}
        </button>
        <button
          type="button"
          className={`${button} border-indigo-600 bg-indigo-600 text-white hover:bg-indigo-700 dark:border-indigo-600 dark:hover:bg-indigo-700`}
          disabled={busy !== null}
          onClick={() => send('submit')}
        >
          {busy === 'submit' ? 'Submitting...' : `Submit (all ${visibleCount + runner.hiddenCount} tests)`}
        </button>
        <button type="button" className={button} disabled={busy !== null} onClick={() => { setCode(runner.starterCode); setResult(null); }}>
          Reset code
        </button>
      </div>

      <div aria-live="polite" className="space-y-3">
        {error && <p className="rounded border border-red-300 bg-red-50 p-3 text-sm text-red-900 dark:border-red-800 dark:bg-red-950 dark:text-red-200">{error}</p>}
        {result?.compileError && <Pre label="Compilation error" text={result.compileError} />}
        {result && !result.compileError && (
          <>
            <p className="flex items-center gap-2 text-sm">
              <span className={badge(result.verdict === 'accepted')}>{VERDICT_LABEL[result.verdict]}</span>
              <span>{result.passed} of {result.total} tests passed</span>
              {result.mode === 'run' && result.verdict === 'accepted' && <span className="text-zinc-500">Submit to check the hidden tests.</span>}
            </p>
            <ul className="space-y-2">
              {result.cases.map((c) => (
                <Case key={c.index} c={c} label={c.hidden ? `Hidden test ${c.index - visibleCount + 1}` : `Sample test ${c.index + 1}`} />
              ))}
            </ul>
          </>
        )}
      </div>
    </div>
  );
}
