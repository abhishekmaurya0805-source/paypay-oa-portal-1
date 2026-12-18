package com.example.ppoa;

import java.util.HashMap;
import java.util.Map;

/** PP-055: index of the first character that appears exactly once. */
public final class FirstUniqueCharacter {
    private FirstUniqueCharacter() {}

    /** Returns -1 if every character repeats (or the string is empty). */
    public static int solve(String s) {
        // Pass 1: count each character.
        Map<Character, Integer> counts = new HashMap<>();
        for (char c : s.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        // Pass 2: the first character whose count is 1 wins.
        for (int i = 0; i < s.length(); i++) {
            if (counts.get(s.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }
}
