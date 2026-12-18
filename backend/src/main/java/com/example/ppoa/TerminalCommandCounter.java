package com.example.ppoa;

/** PP-059: count cp / ls / mv executions when entries may be "!n" history references. */
public final class TerminalCommandCounter {
    private TerminalCommandCounter() {}

    /**
     * Returns {cp, ls, mv} execution counts. Each entry is resolved to a real command by
     * following "!n" (one-based position) until a plain command is reached. O(n) with memo.
     */
    public static int[] solve(String[] commands) {
        String[] resolved = new String[commands.length]; // memo: real command per position
        int[] counts = new int[3];
        for (int i = 0; i < commands.length; i++) {
            String command = resolve(commands, resolved, i);
            switch (command) {
                case "cp" -> counts[0]++;
                case "ls" -> counts[1]++;
                case "mv" -> counts[2]++;
                default -> throw new IllegalArgumentException("unknown command: " + command);
            }
        }
        return counts;
    }

    private static String resolve(String[] commands, String[] resolved, int start) {
        int position = start;
        int steps = 0;
        // Follow the chain of references; a chain longer than the array must be a cycle.
        while (resolved[position] == null && commands[position].startsWith("!")) {
            int target = Integer.parseInt(commands[position].substring(1)) - 1; // to zero-based
            if (target < 0 || target >= commands.length || ++steps > commands.length) {
                throw new IllegalArgumentException("bad or cyclic reference at " + (position + 1));
            }
            position = target;
        }
        String real = resolved[position] != null ? resolved[position] : commands[position];
        resolved[start] = real; // remember for later entries that point here
        return real;
    }

    /** Simple version: re-walk the chain for every entry, no memo. */
    public static int[] bruteForce(String[] commands) {
        int[] counts = new int[3];
        for (int i = 0; i < commands.length; i++) {
            String command = commands[i];
            int guard = 0;
            while (command.startsWith("!")) {
                if (++guard > commands.length) {
                    throw new IllegalArgumentException("cyclic reference");
                }
                command = commands[Integer.parseInt(command.substring(1)) - 1];
            }
            switch (command) {
                case "cp" -> counts[0]++;
                case "ls" -> counts[1]++;
                case "mv" -> counts[2]++;
                default -> throw new IllegalArgumentException("unknown command: " + command);
            }
        }
        return counts;
    }
}
