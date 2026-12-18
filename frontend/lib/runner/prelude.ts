/**
 * Helper class added to every submission. Parses the JSON-like stdin lines and prints results.
 * Written for Java 13 (the default Judge0 Java), so no records, text blocks or switch expressions.
 */
export const PRELUDE = String.raw`class JIO {
    private JIO() {}

    private static String inner(String s) {
        String t = s.trim();
        return t.substring(1, t.length() - 1).trim();
    }

    static int integer(String s) { return Integer.parseInt(s.trim()); }

    static long longValue(String s) { return Long.parseLong(s.trim()); }

    static int[] ints(String s) {
        String body = inner(s);
        if (body.isEmpty()) return new int[0];
        String[] parts = body.split(",");
        int[] result = new int[parts.length];
        for (int i = 0; i < parts.length; i++) result[i] = Integer.parseInt(parts[i].trim());
        return result;
    }

    static int[][] grid(String s) {
        String body = inner(s);
        java.util.List<int[]> rows = new java.util.ArrayList<>();
        int depth = 0;
        int start = -1;
        for (int i = 0; i < body.length(); i++) {
            char c = body.charAt(i);
            if (c == '[') {
                if (depth++ == 0) start = i;
            } else if (c == ']') {
                if (--depth == 0) rows.add(ints(body.substring(start, i + 1)));
            }
        }
        return rows.toArray(new int[0][]);
    }

    static String str(String s) {
        String t = s.trim();
        if (t.length() >= 2 && t.startsWith("\"") && t.endsWith("\"")) return t.substring(1, t.length() - 1);
        return t;
    }

    static String[] strs(String s) {
        String body = inner(s);
        java.util.List<String> items = new java.util.ArrayList<>();
        if (body.isEmpty()) return new String[0];
        boolean inQuote = false;
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < body.length(); i++) {
            char c = body.charAt(i);
            if (c == '"') inQuote = !inQuote;
            if (c == ',' && !inQuote) {
                items.add(str(current.toString()));
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        items.add(str(current.toString()));
        return items.toArray(new String[0]);
    }

    static long[] longs(String s) {
        String body = inner(s);
        if (body.isEmpty()) return new long[0];
        String[] parts = body.split(",");
        long[] result = new long[parts.length];
        for (int i = 0; i < parts.length; i++) result[i] = Long.parseLong(parts[i].trim());
        return result;
    }

    /** Parses [["a","b"],["c"]] into a String[][]. */
    static String[][] strGrid(String s) {
        String body = inner(s);
        java.util.List<String[]> rows = new java.util.ArrayList<>();
        int depth = 0;
        int start = -1;
        boolean inQuote = false;
        for (int i = 0; i < body.length(); i++) {
            char c = body.charAt(i);
            if (c == '"') inQuote = !inQuote;
            if (inQuote) continue;
            if (c == '[') {
                if (depth++ == 0) start = i;
            } else if (c == ']') {
                if (--depth == 0) rows.add(strs(body.substring(start, i + 1)));
            }
        }
        return rows.toArray(new String[0][]);
    }

    /**
     * Formats any result as JSON-like text: int[]/long[]/boolean[]/char[]/Object[] and
     * java.util.List of the same (nested), Strings and Characters in double quotes,
     * numbers and booleans bare. Use this for nested results such as List<List<Integer>>.
     */
    static String outAny(Object value) {
        if (value == null) return "null";
        if (value instanceof String) return "\"" + value + "\"";
        if (value instanceof Character) return "\"" + value + "\"";
        if (value instanceof Number || value instanceof Boolean) return String.valueOf(value);
        java.util.List<String> parts = new java.util.ArrayList<>();
        if (value instanceof int[]) { for (int x : (int[]) value) parts.add(String.valueOf(x)); }
        else if (value instanceof long[]) { for (long x : (long[]) value) parts.add(String.valueOf(x)); }
        else if (value instanceof boolean[]) { for (boolean x : (boolean[]) value) parts.add(String.valueOf(x)); }
        else if (value instanceof char[]) { for (char x : (char[]) value) parts.add("\"" + x + "\""); }
        else if (value instanceof Object[]) { for (Object x : (Object[]) value) parts.add(outAny(x)); }
        else if (value instanceof java.util.List) { for (Object x : (java.util.List<?>) value) parts.add(outAny(x)); }
        else return String.valueOf(value);
        return "[" + String.join(",", parts) + "]";
    }

    static String out(int value) { return String.valueOf(value); }
    static String out(long value) { return String.valueOf(value); }
    static String out(boolean value) { return String.valueOf(value); }
    static String out(String value) { return "\"" + value + "\""; }

    static String out(int[] values) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < values.length; i++) {
            if (i > 0) sb.append(",");
            sb.append(values[i]);
        }
        return sb.append("]").toString();
    }

    static void result(String value) { System.out.println("@@RESULT@@" + value); }
}`;

export const RESULT_MARKER = '@@RESULT@@';
