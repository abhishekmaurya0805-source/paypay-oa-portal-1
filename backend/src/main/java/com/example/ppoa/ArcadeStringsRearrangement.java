package com.example.ppoa;

/** Arcade Intro: can the strings be ordered so neighbours differ in exactly one character? */
public final class ArcadeStringsRearrangement {
    private ArcadeStringsRearrangement() {}

    public static boolean stringsRearrangement(String[] inputArray) {
        boolean[] used = new boolean[inputArray.length];
        // try every string as the starting one
        for (int start = 0; start < inputArray.length; start++) {
            used[start] = true;
            if (extend(inputArray, used, start, 1)) {
                return true;
            }
            used[start] = false;
        }
        return false;
    }

    // backtracking: 'placed' strings are already in the chain, 'last' is the chain's end
    private static boolean extend(String[] words, boolean[] used, int last, int placed) {
        if (placed == words.length) {
            return true;
        }
        for (int next = 0; next < words.length; next++) {
            if (!used[next] && differByOne(words[last], words[next])) {
                used[next] = true;
                if (extend(words, used, next, placed + 1)) {
                    return true;
                }
                used[next] = false; // undo and try another
            }
        }
        return false;
    }

    private static boolean differByOne(String a, String b) {
        int differences = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                differences++;
            }
        }
        return differences == 1;
    }
}
