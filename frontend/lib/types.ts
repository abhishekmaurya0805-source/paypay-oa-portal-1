import type { Runner } from './runner/types';

export interface Question {
  id: string;
  title: string;
  aliases: string[];
  frequency: string;
  basis: 'reported' | 'inferred';
  verified: boolean;
  collection?: string;
  thoughtProcess?: string[];
  confidence: string;
  source_note?: string;
  difficulty: 'Easy' | 'Medium' | 'Hard';
  topics: string[];
  tags: string[];
  description: string;
  constraints: string[];
  bruteForce: string;
  optimized: string;
  complexity: { time: string; space: string };
  edgeCases: string[];
  dryRun: string;
  interview: string;
  alternatives: string[];
  variations: string[];
  reported_sources: string[];
  test_cases: { input: string; output: string }[];
  related: string[];
  javaCode: string;
  javaTest: string;
  runner?: Runner;
}

export type QuestionSummary = Pick<
  Question,
  'id' | 'title' | 'aliases' | 'difficulty' | 'topics' | 'tags' | 'description' | 'optimized' | 'basis' | 'variations' | 'collection'
>;

export const TOPIC_FILTERS = [
  'Arrays', 'Strings', 'HashMap', 'Graphs', 'Trees', 'Dynamic Programming', 'BFS', 'DFS',
  'Backtracking', 'Greedy', 'Bit Manipulation', 'System Design', 'Concurrency',
] as const;
