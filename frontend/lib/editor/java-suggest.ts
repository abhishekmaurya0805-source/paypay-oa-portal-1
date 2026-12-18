import { ALIASES, KEYWORDS, NOT_TYPES, SNIPPETS, STATICS, TYPES } from './java-library';

export type SuggestionKind = 'method' | 'field' | 'class' | 'keyword' | 'snippet' | 'variable';

export interface Suggestion {
  label: string;
  insertText: string;
  kind: SuggestionKind;
  detail?: string;
  documentation?: string;
  /** insertText uses Monaco snippet syntax ($1, ${2:name}). */
  isSnippet?: boolean;
  /** Lower sorts first. */
  rank: number;
}

interface JType {
  base: string;
  args: string[];
  dims: number;
}

/** "Map<String, List<Integer>>[]" -> { base: "Map", args: ["String", "List<Integer>"], dims: 1 } */
export function parseType(text: string): JType {
  let t = text.trim();
  let dims = 0;
  while (t.endsWith('[]')) {
    dims++;
    t = t.slice(0, -2).trim();
  }
  const lt = t.indexOf('<');
  if (lt < 0) return { base: t, args: [], dims };
  const base = t.slice(0, lt).trim();
  const inner = t.slice(lt + 1, t.lastIndexOf('>'));
  const args: string[] = [];
  let depth = 0;
  let current = '';
  for (const c of inner) {
    if (c === '<') depth++;
    if (c === '>') depth--;
    if (c === ',' && depth === 0) {
      args.push(current.trim());
      current = '';
    } else {
      current += c;
    }
  }
  if (current.trim()) args.push(current.trim());
  return { base, args, dims };
}

const PRIMITIVE_BOX: Record<string, string> = { int: 'Integer', long: 'Long', char: 'Character' };

/** Maps a generic placeholder in a member's return type to the variable's real type argument. */
function substitute(returns: string, type: JType): string {
  const isMap = (ALIASES[type.base] ?? type.base).includes('Map');
  const [first = 'Object', second = 'Object'] = type.args;
  const map: Record<string, string> = isMap ? { K: first, V: second } : { E: first };
  return returns.replace(/\b[EKV]\b/g, (m) => map[m] ?? 'Object');
}

interface Member {
  name: string;
  returns: string;
  params: string;
  isMethod: boolean;
  doc: string;
}

const METHOD_RE = /^(.+?)\s+(\w+)\((.*?)\)\s*(?:\|\s*(.*))?$/;
const FIELD_RE = /^(.+?)\s+(\w+)\s*(?:\|\s*(.*))?$/;

function parseMember(line: string): Member | null {
  const m = METHOD_RE.exec(line);
  if (m) return { returns: m[1], name: m[2], params: m[3], isMethod: true, doc: m[4] ?? '' };
  const f = FIELD_RE.exec(line);
  if (f) return { returns: f[1], name: f[2], params: '', isMethod: false, doc: f[3] ?? '' };
  return null;
}

function typeKey(base: string): string | null {
  const key = ALIASES[base] ?? base;
  return TYPES[key] ? key : null;
}

function collectMembers(key: string, seen = new Set<string>()): Member[] {
  if (seen.has(key) || !TYPES[key]) return [];
  seen.add(key);
  const own = TYPES[key].members.map(parseMember).filter((m): m is Member => m !== null);
  const inherited = (TYPES[key].extends ?? []).flatMap((p) => collectMembers(p, seen));
  return [...own, ...inherited, ...collectMembers('Object', seen)];
}

function membersOf(type: JType): Member[] {
  if (type.dims > 0) return collectMembers('Array');
  const key = typeKey(type.base) ?? typeKey(PRIMITIVE_BOX[type.base] ?? '');
  return key ? collectMembers(key) : [];
}

function staticMembers(className: string): Member[] {
  return (STATICS[className] ?? []).map(parseMember).filter((m): m is Member => m !== null);
}

// ---------- reading the user's code ----------

const DECL_RE = /(?:^|[\s(,;{])(?:final\s+)?([A-Za-z_][\w.]*(?:<[^;=(){}]*>)?(?:\[\])*)\s+([A-Za-z_]\w*)\s*(?=[=;,):])/g;
const VAR_RE = /\bvar\s+([A-Za-z_]\w*)\s*=\s*([^;]+)/g;

function inferFromInit(init: string): string | null {
  const text = init.trim();
  const created = /^new\s+([A-Za-z_][\w.]*(?:<[^()]*>)?)\s*[([]/.exec(text);
  if (created) {
    const arr = /^new\s+(\w+)\s*(\[[^\]]*\])+/.exec(text);
    if (arr) return `${arr[1]}${'[]'.repeat((text.match(/\[/g) ?? []).length)}`;
    return created[1];
  }
  if (text.startsWith('"')) return 'String';
  return null;
}

/** name -> declared type text, from local variables, parameters and fields in the source. */
export function declaredTypes(source: string): Map<string, string> {
  const types = new Map<string, string>();
  for (const m of source.matchAll(DECL_RE)) {
    const [, type, name] = m;
    const first = type.split(/[.<[]/)[0];
    if (NOT_TYPES.has(first) || first === 'var' || KEYWORDS.includes(name)) continue;
    types.set(name, type);
  }
  for (const m of source.matchAll(VAR_RE)) {
    const inferred = inferFromInit(m[2]);
    if (inferred) types.set(m[1], inferred);
  }
  return types;
}

// ---------- evaluating the expression before the dot ----------

/** Reads the expression that ends right before `end` (exclusive), e.g. `list.get(0)`. */
function expressionBefore(text: string, end: number): string {
  let i = end - 1;
  let depth = 0;
  while (i >= 0) {
    const c = text[i];
    if (c === ')' || c === ']') depth++;
    else if (c === '(' || c === '[') {
      if (depth === 0) break;
      depth--;
    } else if (depth === 0) {
      if (c === '"') {
        i--;
        while (i >= 0 && text[i] !== '"') i--;
        if (i < 0) break;
      } else if (!/[\w$.]/.test(c)) break;
    }
    i--;
  }
  return text.slice(i + 1, end).trim();
}

function splitTopLevel(expr: string): string[] {
  const parts: string[] = [];
  let depth = 0;
  let current = '';
  let inString = false;
  for (const c of expr) {
    if (c === '"') inString = !inString;
    if (!inString) {
      if (c === '(' || c === '[') depth++;
      if (c === ')' || c === ']') depth--;
      if (c === '.' && depth === 0) {
        parts.push(current);
        current = '';
        continue;
      }
    }
    current += c;
  }
  parts.push(current);
  return parts;
}

type Resolved = { kind: 'instance'; type: JType } | { kind: 'static'; className: string } | null;

function resolveFirst(segment: string, declared: Map<string, string>): Resolved {
  if (segment.startsWith('"')) return { kind: 'instance', type: { base: 'String', args: [], dims: 0 } };
  const name = /^[\w$]+/.exec(segment)?.[0] ?? '';
  const indexCount = (segment.match(/\[/g) ?? []).length;
  const declaredType = declared.get(name);
  if (declaredType) {
    const t = parseType(declaredType);
    return { kind: 'instance', type: { ...t, dims: Math.max(0, t.dims - indexCount) } };
  }
  if (STATICS[name] || (TYPES[name] && /^[A-Z]/.test(name))) return { kind: 'static', className: name };
  return null;
}

function resolveMember(current: Resolved, segment: string): Resolved {
  if (!current) return null;
  const name = /^[\w$]+/.exec(segment)?.[0] ?? '';
  const members = current.kind === 'static' ? staticMembers(current.className) : membersOf(current.type);
  const member = members.find((m) => m.name === name);
  if (!member) return null;
  const returns = current.kind === 'static' ? member.returns : substitute(member.returns, current.type);
  return { kind: 'instance', type: parseType(returns) };
}

function resolveExpression(expr: string, declared: Map<string, string>): Resolved {
  const segments = splitTopLevel(expr);
  let current = resolveFirst(segments[0], declared);
  for (const segment of segments.slice(1)) current = resolveMember(current, segment);
  return current;
}

// ---------- building suggestions ----------

function snippetFor(member: Member): { text: string; isSnippet: boolean } {
  if (!member.isMethod) return { text: member.name, isSnippet: false };
  const params = member.params.trim();
  if (!params) return { text: `${member.name}()`, isSnippet: false };
  const placeholders = params.split(',').map((p, i) => {
    const words = p.trim().split(/\s+/);
    return `\${${i + 1}:${words[words.length - 1].replace(/[^\w]/g, '')}}`;
  });
  return { text: `${member.name}(${placeholders.join(', ')})`, isSnippet: true };
}

function memberSuggestion(member: Member, returns: string, rank: number): Suggestion {
  const { text, isSnippet } = snippetFor(member);
  return {
    label: member.name,
    insertText: text,
    isSnippet,
    kind: member.isMethod ? 'method' : 'field',
    detail: member.isMethod ? `${member.name}(${member.params}): ${returns}` : `${returns} ${member.name}`,
    documentation: member.doc || undefined,
    rank,
  };
}

function inStringOrComment(linePrefix: string): boolean {
  const withoutEscapes = linePrefix.replace(/\\./g, '');
  if (/\/\//.test(withoutEscapes.replace(/"[^"]*"/g, ''))) return true;
  return (withoutEscapes.match(/"/g) ?? []).length % 2 === 1;
}

function generalSuggestions(source: string, declared: Map<string, string>): Suggestion[] {
  const items: Suggestion[] = [];
  for (const s of SNIPPETS) {
    items.push({ label: s.label, insertText: s.body, isSnippet: true, kind: 'snippet', detail: s.detail, rank: 0 });
  }
  for (const [name, type] of declared) {
    items.push({ label: name, insertText: name, kind: 'variable', detail: type, rank: 1 });
  }
  for (const m of source.matchAll(/\b([a-z_]\w*)\s*\([^)]*\)\s*(?:throws [\w, ]+)?\{/g)) {
    if (!['if', 'for', 'while', 'switch', 'catch', 'synchronized'].includes(m[1]) && !declared.has(m[1])) {
      items.push({ label: m[1], insertText: `${m[1]}()`, kind: 'method', detail: 'method in your code', rank: 1 });
    }
  }
  for (const k of KEYWORDS) items.push({ label: k, insertText: k, kind: 'keyword', rank: 3 });
  const classNames = new Set([...Object.keys(TYPES), ...Object.keys(STATICS), ...Object.keys(ALIASES)]);
  for (const c of classNames) {
    if (c === 'Array' || c === 'Entry' || c.includes('.')) continue;
    items.push({ label: c, insertText: c, kind: 'class', rank: 2 });
  }
  const seen = new Set<string>();
  return items.filter((i) => {
    const key = `${i.kind}:${i.label}`;
    if (seen.has(key)) return false;
    seen.add(key);
    return true;
  });
}

/** Suggestions for the cursor at `offset` in `source`. Pure function so it can be unit tested without Monaco. */
export function suggest(source: string, offset: number): Suggestion[] {
  const before = source.slice(0, offset);
  const lineStart = before.lastIndexOf('\n') + 1;
  if (inStringOrComment(before.slice(lineStart))) return [];

  const partial = /[\w$]*$/.exec(before)?.[0] ?? '';
  const wordStart = offset - partial.length;
  const declared = declaredTypes(source);

  if (before[wordStart - 1] === '.') {
    const expr = expressionBefore(before, wordStart - 1);
    if (!expr) return [];
    const resolved = resolveExpression(expr, declared);
    if (!resolved) return [];
    const members = resolved.kind === 'static' ? staticMembers(resolved.className) : membersOf(resolved.type);
    const seen = new Set<string>();
    const items: Suggestion[] = [];
    for (const member of members) {
      const returns = resolved.kind === 'static' ? member.returns : substitute(member.returns, resolved.type);
      const key = `${member.name}(${member.params})`;
      if (seen.has(key)) continue;
      seen.add(key);
      items.push(memberSuggestion(member, returns, 0));
    }
    return items;
  }
  return generalSuggestions(source, declared);
}
