package com.example.ppoa;

/** PP-039: find the first occurrence of a pattern in a text using KMP. */
public final class KmpSearch {
    private KmpSearch() {}

    /** Returns the first index where pattern occurs in text, or -1. Empty pattern gives 0. */
    public static int indexOf(String text, String pattern) {
        if (pattern.isEmpty()) {
            return 0;
        }
        int[] lps = buildLps(pattern);
        int matched = 0; // how many pattern characters currently match
        for (int i = 0; i < text.length(); i++) {
            // On mismatch, fall back to the next-best partial match instead of restarting.
            while (matched > 0 && text.charAt(i) != pattern.charAt(matched)) {
                matched = lps[matched - 1];
            }
            if (text.charAt(i) == pattern.charAt(matched)) {
                matched++;
            }
            if (matched == pattern.length()) {
                return i - pattern.length() + 1;
            }
        }
        return -1;
    }

    /**
     * lps[i] = length of the longest proper prefix of pattern[0..i] that is also
     * a suffix of it. It tells us how far to fall back after a mismatch.
     */
    static int[] buildLps(String pattern) {
        int[] lps = new int[pattern.length()];
        int length = 0;
        for (int i = 1; i < pattern.length(); i++) {
            while (length > 0 && pattern.charAt(i) != pattern.charAt(length)) {
                length = lps[length - 1];
            }
            if (pattern.charAt(i) == pattern.charAt(length)) {
                length++;
            }
            lps[i] = length;
        }
        return lps;
    }

    /** O(n*m): try every start position. */
    public static int bruteForce(String text, String pattern) {
        for (int start = 0; start + pattern.length() <= text.length(); start++) {
            int k = 0;
            while (k < pattern.length() && text.charAt(start + k) == pattern.charAt(k)) {
                k++;
            }
            if (k == pattern.length()) {
                return start;
            }
        }
        return -1;
    }
}
