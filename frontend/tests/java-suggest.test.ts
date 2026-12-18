import { describe, expect, it } from 'vitest';
import { parseType, suggest } from '../lib/editor/java-suggest';

/** Marks the cursor with `|` and returns the labels suggested there. */
function at(code: string): string[] {
  const offset = code.indexOf('|');
  return suggest(code.replace('|', ''), offset).map((s) => s.label);
}

describe('parseType', () => {
  it('reads generics and arrays', () => {
    expect(parseType('Map<String, List<Integer>>[]')).toEqual({ base: 'Map', args: ['String', 'List<Integer>'], dims: 1 });
    expect(parseType('int[][]')).toEqual({ base: 'int', args: [], dims: 2 });
  });
});

describe('member suggestions after a dot', () => {
  it('suggests String methods for a String variable', () => {
    const labels = at('String s = "x";\ns.|');
    expect(labels).toEqual(expect.arrayContaining(['length', 'charAt', 'substring', 'toCharArray']));
    expect(labels).not.toContain('add');
  });

  it('filters nothing by itself: the editor does the prefix filtering', () => {
    expect(at('String s = "x";\ns.ch|')).toContain('charAt');
  });

  it('uses the declared generic type for chained calls', () => {
    expect(at('List<Integer> list = new ArrayList<>();\nlist.get(0).|')).toContain('compareTo');
    expect(at('Map<String, List<Integer>> m = new HashMap<>();\nm.get("a").|')).toContain('add');
    expect(at('Map<String, Integer> m = new HashMap<>();\nm.keySet().|')).toContain('contains');
  });

  it('knows static classes and System.out', () => {
    expect(at('Math.|')).toEqual(expect.arrayContaining(['max', 'min', 'floorMod']));
    expect(at('Arrays.|')).toContain('sort');
    expect(at('System.out.|')).toContain('println');
    expect(at('Integer.|')).toContain('MAX_VALUE');
  });

  it('offers length on arrays but not on Lists', () => {
    expect(at('int[] a = new int[3];\na.|')).toContain('length');
    expect(at('List<Integer> l = new ArrayList<>();\nl.|')).not.toContain('length');
  });

  it('infers var from the initialiser', () => {
    expect(at('var sb = new StringBuilder();\nsb.|')).toContain('append');
    expect(at('var s = "hi";\ns.|')).toContain('charAt');
  });

  it('reads method parameters', () => {
    expect(at('int count(Deque<Integer> stack) {\n  stack.|\n}')).toEqual(expect.arrayContaining(['push', 'pop', 'peek']));
  });

  it('works on a string literal and indexed arrays', () => {
    expect(at('"abc".|')).toContain('length');
    expect(at('String[] words = {};\nwords[0].|')).toContain('trim');
  });

  it('gives method snippets with parameter placeholders', () => {
    const s = suggest('String s = "";\ns.', 'String s = "";\ns.'.length).find((x) => x.label === 'substring' && x.insertText.includes('endIndex'));
    expect(s?.insertText).toBe('substring(${1:beginIndex}, ${2:endIndex})');
    expect(s?.isSnippet).toBe(true);
  });

  it('returns nothing for an unknown variable', () => {
    expect(at('foo.|')).toEqual([]);
  });
});

describe('general suggestions', () => {
  it('offers keywords, snippets, classes and your own variables', () => {
    const labels = at('int total = 0;\nto|');
    expect(labels).toEqual(expect.arrayContaining(['for', 'fori', 'sout', 'record', 'HashMap', 'total']));
  });

  it('suggests nothing inside a string or a comment', () => {
    expect(at('String s = "hel|')).toEqual([]);
    expect(at('int x; // comme|')).toEqual([]);
  });

  it('includes modern Java 25 snippets', () => {
    expect(at('|')).toEqual(expect.arrayContaining(['println', 'sealed', 'instanceof']));
  });
});
