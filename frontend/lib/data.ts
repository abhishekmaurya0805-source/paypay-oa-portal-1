import raw from '@/content/generated/questions.json';
import type { Question, QuestionSummary } from './types';

const questions = raw as Question[];

export const getAllQuestions = (): Question[] => questions;
export const getQuestion = (id: string): Question | undefined => questions.find((q) => q.id === id);

export function getSummaries(): QuestionSummary[] {
  return questions.map(({ id, title, aliases, difficulty, topics, tags, description, optimized, basis, variations, collection }) => ({
    id, title, aliases, difficulty, topics, tags, description, optimized, basis, variations, collection,
  }));
}
