package com.example.ppoa;

/**
 * PP-053: run-length encoding, "aaabb" becomes "a3b2".
 *
 * <p>Spec: every run gets a count, even a run of length 1 ("abc" becomes "a1b1c1"),
 * and the result is returned even if it is longer than the input.
 */
public final class StringCompression {
    private StringCompression() {}

    public static String compress(String s) {
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            int runEnd = i;
            while (runEnd < s.length() && s.charAt(runEnd) == c) {
                runEnd++; // extend the run of equal characters
            }
            out.append(c).append(runEnd - i);
            i = runEnd;
        }
        return out.toString();
    }
}
