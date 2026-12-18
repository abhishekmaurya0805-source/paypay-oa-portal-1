import MiniSearch from 'minisearch';
import type { QuestionSummary } from './types';

export interface Filters {
  query: string;
  topics: string[];
  difficulty: string | null;
  collection?: string | null;
}

export function buildIndex(items: QuestionSummary[]): MiniSearch<QuestionSummary> {
  const index = new MiniSearch<QuestionSummary>({
    fields: ['title', 'aliases', 'topics', 'tags', 'description', 'optimized', 'variations'],
    storeFields: ['id'],
    searchOptions: { prefix: true, fuzzy: 0.2, boost: { title: 3, aliases: 2, topics: 2, tags: 1.5 } },
    extractField: (doc, field) => {
      const value = (doc as unknown as Record<string, unknown>)[field];
      return Array.isArray(value) ? value.join(' ') : String(value ?? '');
    },
  });
  index.addAll(items);
  return index;
}

export function applyFilters(
  items: QuestionSummary[],
  index: MiniSearch<QuestionSummary>,
  { query, topics, difficulty, collection }: Filters,
): QuestionSummary[] {
  const q = query.trim();
  let result = items;
  if (q) {
    const ids = new Set(index.search(q).map((r) => r.id as string));
    const order = index.search(q).map((r) => r.id as string);
    result = order.map((id) => items.find((i) => i.id === id)!).filter((i) => ids.has(i.id));
  }
  return result.filter(
    (i) => (topics.length === 0 || topics.every((t) => i.topics.includes(t))) && (!difficulty || i.difficulty === difficulty) &&
      (!collection || (i.collection ?? 'paypay-inferred') === collection),
  );
}
