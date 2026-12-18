/**
 * A small hand-written model of the Java standard library used for editor suggestions.
 * Member syntax: "ReturnType name(Type param, ...) | doc"  (method)
 *                "Type name | doc"                          (field, no parentheses)
 * Generic placeholders: E (element), K (key), V (value) are replaced by the variable's type arguments.
 */
export interface TypeInfo {
  extends?: string[];
  members: string[];
}

/** Several concrete classes share one description. */
export const ALIASES: Record<string, string> = {
  ArrayList: 'List',
  LinkedList: 'LinkedList',
  Vector: 'List',
  HashSet: 'Set',
  LinkedHashSet: 'Set',
  HashMap: 'Map',
  LinkedHashMap: 'Map',
  ArrayDeque: 'Deque',
  Entry: 'Map.Entry',
  'Map.Entry': 'Map.Entry',
  Stack: 'Stack',
};

const COLLECTION = [
  'boolean add(E e) | Adds an element',
  'boolean addAll(Collection<E> c) | Adds all elements of c',
  'void clear() | Removes every element',
  'boolean contains(Object o) | True if o is present',
  'boolean isEmpty() | True if there are no elements',
  'Iterator<E> iterator() | Iterator over the elements',
  'boolean remove(Object o) | Removes one occurrence of o',
  'int size() | Number of elements',
  'Stream<E> stream() | Sequential stream of the elements',
  'Object[] toArray() | Copies the elements into an array',
  'void forEach(Consumer<E> action) | Runs action for each element',
  'boolean removeIf(Predicate<E> filter) | Removes elements matching filter',
];

export const TYPES: Record<string, TypeInfo> = {
  Object: { members: ['boolean equals(Object o)', 'int hashCode()', 'String toString()'] },
  String: {
    members: [
      'int length() | Number of characters',
      'char charAt(int index) | Character at index',
      'String substring(int beginIndex) | From beginIndex to the end',
      'String substring(int beginIndex, int endIndex) | endIndex is exclusive',
      'int indexOf(String str) | First index of str, or -1',
      'int indexOf(char c) | First index of c, or -1',
      'int lastIndexOf(String str) | Last index of str, or -1',
      'boolean contains(CharSequence s) | True if s occurs inside',
      'boolean startsWith(String prefix)',
      'boolean endsWith(String suffix)',
      'boolean equals(Object o) | Content comparison',
      'boolean equalsIgnoreCase(String other)',
      'int compareTo(String other) | Lexicographic comparison',
      'boolean isEmpty() | True if length is 0',
      'boolean isBlank() | True if empty or only whitespace',
      'String trim() | Removes leading and trailing spaces',
      'String strip() | Removes leading and trailing whitespace',
      'String toLowerCase()',
      'String toUpperCase()',
      'char[] toCharArray() | Copies the characters into an array',
      'String[] split(String regex) | Splits around matches of regex',
      'String replace(CharSequence target, CharSequence replacement)',
      'String replaceAll(String regex, String replacement)',
      'String repeat(int count) | Repeats the string count times',
      'String concat(String str)',
      'boolean matches(String regex)',
      'IntStream chars() | Stream of the character codes',
      'int hashCode()',
    ],
  },
  StringBuilder: {
    members: [
      'StringBuilder append(Object x) | Appends x',
      'StringBuilder insert(int offset, Object x) | Inserts x at offset',
      'StringBuilder reverse() | Reverses the characters in place',
      'StringBuilder deleteCharAt(int index)',
      'StringBuilder delete(int start, int end) | end is exclusive',
      'StringBuilder replace(int start, int end, String str)',
      'void setCharAt(int index, char ch)',
      'void setLength(int newLength)',
      'char charAt(int index)',
      'int length()',
      'int indexOf(String str)',
      'boolean isEmpty()',
      'String toString() | Converts to an immutable String',
    ],
  },
  Collection: { members: COLLECTION },
  List: {
    extends: ['Collection'],
    members: [
      'E get(int index) | Element at index',
      'E set(int index, E element) | Replaces the element, returns the old one',
      'void add(int index, E element) | Inserts at index',
      'E remove(int index) | Removes and returns the element at index',
      'int indexOf(Object o) | First index of o, or -1',
      'int lastIndexOf(Object o)',
      'List<E> subList(int fromIndex, int toIndex) | toIndex is exclusive',
      'void sort(Comparator<E> c) | Sorts in place (null = natural order)',
      'E getFirst() | First element (Java 21)',
      'E getLast() | Last element (Java 21)',
      'E removeFirst() | (Java 21)',
      'E removeLast() | (Java 21)',
      'List<E> reversed() | Reverse-ordered view (Java 21)',
    ],
  },
  Set: { extends: ['Collection'], members: ['boolean retainAll(Collection<E> c) | Keeps only elements also in c', 'boolean removeAll(Collection<E> c)', 'boolean containsAll(Collection<E> c)'] },
  TreeSet: {
    extends: ['Set'],
    members: [
      'E first() | Smallest element',
      'E last() | Largest element',
      'E floor(E e) | Greatest element <= e',
      'E ceiling(E e) | Smallest element >= e',
      'E lower(E e) | Greatest element < e',
      'E higher(E e) | Smallest element > e',
      'E pollFirst() | Removes and returns the smallest',
      'E pollLast() | Removes and returns the largest',
    ],
  },
  Queue: {
    extends: ['Collection'],
    members: [
      'boolean offer(E e) | Adds to the tail',
      'E poll() | Removes the head, or null if empty',
      'E peek() | Looks at the head, or null if empty',
      'E remove() | Removes the head, throws if empty',
      'E element() | Looks at the head, throws if empty',
    ],
  },
  Deque: {
    extends: ['Queue'],
    members: [
      'void push(E e) | Adds to the front',
      'E pop() | Removes the front, throws if empty',
      'void addFirst(E e)',
      'void addLast(E e)',
      'boolean offerFirst(E e)',
      'boolean offerLast(E e)',
      'E pollFirst() | Removes the front, or null',
      'E pollLast() | Removes the back, or null',
      'E peekFirst() | Front element, or null',
      'E peekLast() | Back element, or null',
      'E removeFirst()',
      'E removeLast()',
      'E getFirst()',
      'E getLast()',
    ],
  },
  LinkedList: { extends: ['List', 'Deque'], members: [] },
  PriorityQueue: { extends: ['Queue'], members: [] },
  Stack: {
    extends: ['List'],
    members: ['E push(E item)', 'E pop()', 'E peek()', 'boolean empty() | True if the stack has no elements', 'int search(Object o)'],
  },
  Iterator: { members: ['boolean hasNext()', 'E next()', 'void remove()'] },
  Map: {
    members: [
      'V put(K key, V value) | Associates value with key',
      'V get(Object key) | Value for key, or null',
      'V getOrDefault(Object key, V defaultValue)',
      'boolean containsKey(Object key)',
      'boolean containsValue(Object value)',
      'V remove(Object key)',
      'int size()',
      'boolean isEmpty()',
      'void clear()',
      'Set<K> keySet() | The keys',
      'Collection<V> values() | The values',
      'Set<Map.Entry<K,V>> entrySet() | The key/value pairs',
      'V putIfAbsent(K key, V value)',
      'V computeIfAbsent(K key, Function<K,V> mappingFunction)',
      'V computeIfPresent(K key, BiFunction<K,V,V> remappingFunction)',
      'V merge(K key, V value, BiFunction<V,V,V> remappingFunction)',
      'void putAll(Map<K,V> m)',
      'void forEach(BiConsumer<K,V> action)',
    ],
  },
  TreeMap: {
    extends: ['Map'],
    members: [
      'K firstKey()',
      'K lastKey()',
      'Map.Entry<K,V> firstEntry()',
      'Map.Entry<K,V> lastEntry()',
      'K floorKey(K key) | Greatest key <= key',
      'K ceilingKey(K key) | Smallest key >= key',
      'K lowerKey(K key)',
      'K higherKey(K key)',
      'Map.Entry<K,V> pollFirstEntry()',
      'Map.Entry<K,V> pollLastEntry()',
    ],
  },
  'Map.Entry': { members: ['K getKey()', 'V getValue()', 'V setValue(V value)'] },
  Integer: {
    members: ['int intValue()', 'int compareTo(Integer other)', 'boolean equals(Object o)', 'String toString()', 'int hashCode()'],
  },
  Long: { members: ['long longValue()', 'int compareTo(Long other)', 'boolean equals(Object o)', 'String toString()'] },
  Character: { members: ['char charValue()', 'int compareTo(Character other)', 'boolean equals(Object o)'] },
  Random: {
    members: ['int nextInt(int bound) | 0 (inclusive) to bound (exclusive)', 'long nextLong()', 'boolean nextBoolean()', 'double nextDouble()'],
  },
  PrintStream: {
    members: [
      'void println(Object x) | Prints x and a newline',
      'void print(Object x) | Prints x',
      'PrintStream printf(String format, Object... args)',
      'PrintStream format(String format, Object... args)',
    ],
  },
  IntStream: {
    members: ['int sum()', 'IntStream filter(IntPredicate p)', 'IntStream map(IntUnaryOperator f)', 'int[] toArray()', 'long count()', 'int max()', 'int min()'],
  },
  Stream: {
    members: ['Stream<E> filter(Predicate<E> p)', 'long count()', 'List<E> toList()', 'void forEach(Consumer<E> action)'],
  },
  Array: { members: ['int length | Number of elements', 'Object clone() | Copies the array'] },
};

/** `ClassName.` completions. */
export const STATICS: Record<string, string[]> = {
  Math: [
    'int max(int a, int b)', 'int min(int a, int b)', 'int abs(int a)', 'double pow(double a, double b)', 'double sqrt(double a)',
    'double floor(double a)', 'double ceil(double a)', 'long round(double a)', 'int floorMod(int x, int y) | Modulo that is never negative for positive y',
    'int floorDiv(int x, int y)', 'double log(double a)', 'double log10(double a)', 'double cbrt(double a)', 'double hypot(double x, double y)',
    'double random()', 'int signum(int a)', 'int addExact(int x, int y) | Throws on overflow', 'int multiplyExact(int x, int y) | Throws on overflow',
    'int toIntExact(long value) | Throws if it does not fit', 'double PI | The constant pi',
  ],
  Arrays: [
    'void sort(int[] a) | Sorts ascending', 'void sort(int[] a, int fromIndex, int toIndex)', 'void sort(Object[] a, Comparator c)',
    'void fill(int[] a, int val)', 'String toString(int[] a)', 'String deepToString(Object[] a)', 'int[] copyOf(int[] original, int newLength)',
    'int[] copyOfRange(int[] original, int from, int to)', 'List<E> asList(Object... a)', 'boolean equals(int[] a, int[] b)',
    'IntStream stream(int[] array)', 'int binarySearch(int[] a, int key)', 'int hashCode(int[] a)',
  ],
  Collections: [
    'void sort(List<E> list)', 'void sort(List<E> list, Comparator c)', 'void reverse(List<E> list)', 'void shuffle(List<E> list)',
    'void swap(List<E> list, int i, int j)', 'E max(Collection<E> coll)', 'E min(Collection<E> coll)', 'List<E> emptyList()',
    'List<E> singletonList(Object o)', 'List<E> unmodifiableList(List<E> list)', 'int frequency(Collection<E> c, Object o)',
    'Comparator reverseOrder()', 'List<E> nCopies(int n, Object o)',
  ],
  Integer: [
    'int parseInt(String s)', 'Integer valueOf(int i)', 'String toString(int i)', 'int compare(int x, int y)', 'int max(int a, int b)',
    'int min(int a, int b)', 'int sum(int a, int b)', 'String toBinaryString(int i)', 'int bitCount(int i)', 'int signum(int i)',
    'int MAX_VALUE | 2147483647', 'int MIN_VALUE | -2147483648',
  ],
  Long: ['long parseLong(String s)', 'Long valueOf(long l)', 'int compare(long x, long y)', 'long max(long a, long b)', 'long min(long a, long b)', 'long MAX_VALUE', 'long MIN_VALUE'],
  Character: [
    'boolean isDigit(char ch)', 'boolean isLetter(char ch)', 'boolean isLetterOrDigit(char ch)', 'boolean isUpperCase(char ch)',
    'boolean isLowerCase(char ch)', 'boolean isWhitespace(char ch)', 'char toUpperCase(char ch)', 'char toLowerCase(char ch)',
    'int getNumericValue(char ch) | Digit value of a character', 'Character valueOf(char c)',
  ],
  String: ['String valueOf(Object obj)', 'String format(String format, Object... args)', 'String join(CharSequence delimiter, Object... elements)'],
  Objects: ['boolean equals(Object a, Object b)', 'int hash(Object... values)', 'Object requireNonNull(Object obj)', 'int hashCode(Object o)'],
  System: [
    'PrintStream out | Standard output', 'PrintStream err | Standard error', 'long currentTimeMillis()', 'long nanoTime()',
    'void arraycopy(Object src, int srcPos, Object dest, int destPos, int length)',
  ],
  List: ['List<E> of(Object... elements) | Immutable list', 'List<E> copyOf(Collection<E> coll)'],
  Set: ['Set<E> of(Object... elements) | Immutable set'],
  Map: ['Map<K,V> of(Object... keysAndValues) | Immutable map', 'Map.Entry<K,V> entry(Object k, Object v)'],
  Comparator: [
    'Comparator comparingInt(ToIntFunction keyExtractor)', 'Comparator comparing(Function keyExtractor)',
    'Comparator naturalOrder()', 'Comparator reverseOrder()',
  ],
  IntStream: ['IntStream range(int start, int end) | end exclusive', 'IntStream rangeClosed(int start, int end) | end inclusive', 'IntStream of(int... values)'],
  IO: ['void println(Object obj) | Prints a line (Java 25)', 'void print(Object obj) | Prints (Java 25)', 'String readln() | Reads a line (Java 25)'],
};

export const KEYWORDS = [
  'abstract', 'boolean', 'break', 'byte', 'case', 'catch', 'char', 'class', 'continue', 'default', 'do', 'double', 'else', 'enum',
  'extends', 'false', 'final', 'finally', 'float', 'for', 'if', 'implements', 'import', 'instanceof', 'int', 'interface', 'long',
  'new', 'null', 'permits', 'private', 'protected', 'public', 'record', 'return', 'sealed', 'short', 'static', 'super', 'switch',
  'this', 'throw', 'throws', 'true', 'try', 'var', 'void', 'while', 'yield',
];

/** Words that can look like a type in a declaration but are not. */
export const NOT_TYPES = new Set([
  'return', 'new', 'else', 'case', 'throw', 'yield', 'import', 'package', 'instanceof', 'goto', 'assert', 'extends', 'implements', 'permits',
]);

export interface SnippetDef {
  label: string;
  detail: string;
  body: string;
}

export const SNIPPETS: SnippetDef[] = [
  { label: 'fori', detail: 'for loop over an index', body: 'for (int ${1:i} = 0; ${1:i} < ${2:n}; ${1:i}++) {\n\t$0\n}' },
  { label: 'forr', detail: 'for loop counting down', body: 'for (int ${1:i} = ${2:n} - 1; ${1:i} >= 0; ${1:i}--) {\n\t$0\n}' },
  { label: 'foreach', detail: 'enhanced for loop', body: 'for (${1:var} ${2:item} : ${3:items}) {\n\t$0\n}' },
  { label: 'while', detail: 'while loop', body: 'while (${1:condition}) {\n\t$0\n}' },
  { label: 'if', detail: 'if statement', body: 'if (${1:condition}) {\n\t$0\n}' },
  { label: 'ifelse', detail: 'if / else', body: 'if (${1:condition}) {\n\t$2\n} else {\n\t$0\n}' },
  { label: 'switch', detail: 'switch expression (Java 14+)', body: 'switch (${1:value}) {\n\tcase ${2:1} -> $3;\n\tdefault -> $0;\n}' },
  { label: 'try', detail: 'try / catch', body: 'try {\n\t$1\n} catch (${2:Exception} ${3:e}) {\n\t$0\n}' },
  { label: 'sout', detail: 'System.out.println', body: 'System.out.println($0);' },
  { label: 'println', detail: 'IO.println (Java 25)', body: 'IO.println($0);' },
  { label: 'record', detail: 'record type (Java 16+)', body: 'record ${1:Point}(${2:int x}, ${3:int y}) {}' },
  { label: 'sealed', detail: 'sealed interface (Java 17+)', body: 'sealed interface ${1:Shape} permits ${2:Circle}, ${3:Square} {}' },
  { label: 'instanceof', detail: 'pattern matching instanceof (Java 16+)', body: 'if (${1:obj} instanceof ${2:String} ${3:s}) {\n\t$0\n}' },
  { label: 'newarray', detail: 'new int[n]', body: 'int[] ${1:arr} = new int[${2:n}];' },
  { label: 'newgrid', detail: 'new int[rows][cols]', body: 'int[][] ${1:grid} = new int[${2:rows}][${3:cols}];' },
  { label: 'newlist', detail: 'ArrayList', body: 'List<${1:Integer}> ${2:list} = new ArrayList<>();' },
  { label: 'newmap', detail: 'HashMap', body: 'Map<${1:String}, ${2:Integer}> ${3:map} = new HashMap<>();' },
  { label: 'newset', detail: 'HashSet', body: 'Set<${1:Integer}> ${2:set} = new HashSet<>();' },
  { label: 'newdeque', detail: 'ArrayDeque (stack / queue)', body: 'Deque<${1:Integer}> ${2:deque} = new ArrayDeque<>();' },
  { label: 'newpq', detail: 'PriorityQueue', body: 'PriorityQueue<${1:Integer}> ${2:pq} = new PriorityQueue<>();' },
  { label: 'maxheap', detail: 'PriorityQueue with largest first', body: 'PriorityQueue<${1:Integer}> ${2:pq} = new PriorityQueue<>(Collections.reverseOrder());' },
  { label: 'dirs', detail: '4-direction offsets for grids', body: 'int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};' },
  { label: 'sortby', detail: 'sort with a comparator', body: '${1:list}.sort((a, b) -> ${2:a - b});' },
];
