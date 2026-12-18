import type { Monaco } from '@monaco-editor/react';
import { suggest, type SuggestionKind } from './java-suggest';

const registered = new WeakSet<object>();

/** The few Monaco shapes used here (the full monaco-editor typings are not installed). */
interface TextModel {
  getValue(): string;
  getOffsetAt(position: Position): number;
  getWordUntilPosition(position: Position): { startColumn: number; endColumn: number };
}
interface Position {
  lineNumber: number;
  column: number;
}

/** Adds Java auto-complete (members after a dot, snippets, keywords, your own variables) to a Monaco instance. Safe to call twice. */
export function registerJavaSuggestions(monaco: Monaco): void {
  if (registered.has(monaco)) return;
  registered.add(monaco);

  const kinds: Record<SuggestionKind, number> = {
    method: monaco.languages.CompletionItemKind.Method,
    field: monaco.languages.CompletionItemKind.Field,
    class: monaco.languages.CompletionItemKind.Class,
    keyword: monaco.languages.CompletionItemKind.Keyword,
    snippet: monaco.languages.CompletionItemKind.Snippet,
    variable: monaco.languages.CompletionItemKind.Variable,
  };

  monaco.languages.registerCompletionItemProvider('java', {
    triggerCharacters: ['.'],
    provideCompletionItems(model: TextModel, position: Position) {
      const word = model.getWordUntilPosition(position);
      const range = {
        startLineNumber: position.lineNumber,
        endLineNumber: position.lineNumber,
        startColumn: word.startColumn,
        endColumn: word.endColumn,
      };
      const items = suggest(model.getValue(), model.getOffsetAt(position));
      return {
        suggestions: items.map((item) => ({
          label: { label: item.label, detail: item.detail && item.kind !== 'variable' ? ` ${item.detail}` : undefined },
          kind: kinds[item.kind],
          insertText: item.insertText,
          insertTextRules: item.isSnippet ? monaco.languages.CompletionItemInsertTextRule.InsertAsSnippet : undefined,
          detail: item.detail,
          documentation: item.documentation,
          sortText: `${item.rank}${item.label}`,
          range,
        })),
      };
    },
  });
}
