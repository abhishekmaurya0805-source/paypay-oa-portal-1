import { describe, expect, it } from 'vitest';
import { applyFilters, buildIndex } from '../lib/search';
import type { QuestionSummary } from '../lib/types';

const item = (id: string, title: string, topics: string[], difficulty: QuestionSummary['difficulty']): QuestionSummary => ({
  id, title, aliases: [], difficulty, topics, tags: [], description: `${title} description`, optimized: '', basis: 'inferred', variations: [],
});
const items = [
  item('PP-001', 'Two Sum', ['Arrays', 'HashMap'], 'Easy'),
  item('PP-002', 'Coin Change', ['Dynamic Programming'], 'Medium'),
  item('PP-003', 'Number of Islands', ['Graphs', 'BFS'], 'Medium'),
];
const index = buildIndex(items);
const none = { query: '', topics: [], difficulty: null };

describe('search', () => {
  it('returns everything with no filters', () => expect(applyFilters(items, index, none)).toHaveLength(3));
  it('finds by title keyword', () => expect(applyFilters(items, index, { ...none, query: 'coin' })[0].id).toBe('PP-002'));
  it('tolerates typos', () => expect(applyFilters(items, index, { ...none, query: 'islnds' })[0]?.id).toBe('PP-003'));
  it('filters by topic', () => expect(applyFilters(items, index, { ...none, topics: ['BFS'] }).map((i) => i.id)).toEqual(['PP-003']));
  it('filters by difficulty', () => expect(applyFilters(items, index, { ...none, difficulty: 'Easy' })).toHaveLength(1));
  it('combines query and filters', () => expect(applyFilters(items, index, { query: 'sum', topics: ['Graphs'], difficulty: null })).toHaveLength(0));
});
