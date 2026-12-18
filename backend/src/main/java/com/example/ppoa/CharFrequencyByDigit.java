package com.example.ppoa;

import java.util.List;

/**
 * PP-050: digit frequency per position.
 *
 * <p>Spec: input is a list of numeric strings that all have the same length L.
 * Result is an int[L][10] where result[p][d] = how many strings have digit d at
 * position p (0 = leftmost). An empty list gives an empty array. A non-digit
 * character or unequal lengths throws IllegalArgumentException.
 */
public final class CharFrequencyByDigit {
    private CharFrequencyByDigit() {}

    public static int[][] solve(List<String> numbers) {
        if (numbers.isEmpty()) {
            return new int[0][10];
        }
        int length = numbers.get(0).length();
        int[][] counts = new int[length][10];
        for (String s : numbers) {
            if (s.length() != length) {
                throw new IllegalArgumentException("all strings must have the same length");
            }
            for (int p = 0; p < length; p++) {
                char c = s.charAt(p);
                if (c < '0' || c > '9') {
                    throw new IllegalArgumentException("not a digit: " + c);
                }
                counts[p][c - '0']++;
            }
        }
        return counts;
    }
}
