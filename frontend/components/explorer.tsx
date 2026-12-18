'use client';
import Link from 'next/link';
import { useMemo, useState } from 'react';
import { applyFilters, buildIndex } from '@/lib/search';
import { TOPIC_FILTERS, type QuestionSummary } from '@/lib/types';

const DIFFICULTIES = ['Easy', 'Medium', 'Hard'];
const COLLECTIONS: [string, string][] = [
  ['paypay-inferred', 'PayPay-style'],
  ['codesignal-practice', 'CodeSignal practice'],
  ['codesignal-arcade', 'CodeSignal Arcade'],
];

export function Explorer({ items }: { items: QuestionSummary[] }) {
  const [query, setQuery] = useState('');
  const [topics, setTopics] = useState<string[]>([]);
  const [difficulty, setDifficulty] = useState<string | null>(null);
  const [collection, setCollection] = useState<string | null>(null);
  const index = useMemo(() => buildIndex(items), [items]);
  const results = useMemo(() => applyFilters(items, index, { query, topics, difficulty, collection }), [items, index, query, topics, difficulty, collection]);
  const toggle = (t: string) => setTopics((p) => (p.includes(t) ? p.filter((x) => x !== t) : [...p, t]));
  const chip = (active: boolean) =>
    `rounded-full border px-3 py-1 text-xs ${active ? 'border-indigo-600 bg-indigo-600 text-white' : 'border-zinc-300 hover:bg-zinc-100 dark:border-zinc-700 dark:hover:bg-zinc-800'}`;

  return (
    <div className="space-y-4">
      <input
        type="search"
        value={query}
        onChange={(e) => setQuery(e.target.value)}
        placeholder="Search problems, topics, tags..."
        aria-label="Search"
        className="w-full rounded-lg border border-zinc-300 bg-transparent px-4 py-2 dark:border-zinc-700"
      />
      <div className="flex flex-wrap gap-2" role="group" aria-label="Topic filters">
        {TOPIC_FILTERS.map((t) => (
          <button key={t} type="button" aria-pressed={topics.includes(t)} onClick={() => toggle(t)} className={chip(topics.includes(t))}>{t}</button>
        ))}
      </div>
      <div className="flex flex-wrap gap-2" role="group" aria-label="Difficulty filters">
        {DIFFICULTIES.map((d) => (
          <button key={d} type="button" aria-pressed={difficulty === d} onClick={() => setDifficulty(difficulty === d ? null : d)} className={chip(difficulty === d)}>{d}</button>
        ))}
      </div>
      <div className="flex flex-wrap gap-2" role="group" aria-label="Collection filters">
        {COLLECTIONS.map(([c, label]) => (
          <button key={c} type="button" aria-pressed={collection === c} onClick={() => setCollection(collection === c ? null : c)} className={chip(collection === c)}>{label}</button>
        ))}
      </div>
      <p className="text-sm text-zinc-500" aria-live="polite">{results.length} of {items.length} problems</p>
      <ul className="grid gap-3 sm:grid-cols-2">
        {results.map((q) => (
          <li key={q.id}>
            <Link href={`/q/${q.id}`} className="block h-full rounded-lg border border-zinc-200 p-4 hover:border-indigo-500 dark:border-zinc-800">
              <div className="flex items-center justify-between text-xs text-zinc-500"><span>{q.id}</span><span>{q.difficulty}</span></div>
              <h2 className="mt-1 font-medium">{q.title}</h2>
              <p className="mt-1 line-clamp-2 text-sm text-zinc-600 dark:text-zinc-400">{q.description}</p>
              <div className="mt-2 flex flex-wrap gap-1 text-xs">
                {q.topics.map((t) => <span key={t} className="rounded bg-zinc-100 px-2 py-0.5 dark:bg-zinc-800">{t}</span>)}
                <span className="rounded bg-amber-100 px-2 py-0.5 text-amber-900 dark:bg-amber-900/40 dark:text-amber-200">{q.basis}</span>
              </div>
            </Link>
          </li>
        ))}
      </ul>
      {results.length === 0 && <p className="py-8 text-center text-zinc-500">No matching problems.</p>}
    </div>
  );
}
