package com.example.ppoa;

/** PP-040: substring search with a rolling hash. */
public final class RabinKarp {
    private RabinKarp() {}

    private static final long BASE = 256;
    private static final long MOD = 1_000_000_007L;

    /** Returns the first index where pattern occurs in text, or -1. Empty pattern gives 0. */
    public static int indexOf(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        if (m == 0) {
            return 0;
        }
        if (m > n) {
            return -1;
        }
        // highPower = BASE^(m-1) mod MOD: the weight of the leftmost character in a window.
        long highPower = 1;
        for (int i = 0; i < m - 1; i++) {
            highPower = (highPower * BASE) % MOD;
        }
        long patternHash = 0;
        long windowHash = 0;
        for (int i = 0; i < m; i++) {
            patternHash = (patternHash * BASE + pattern.charAt(i)) % MOD;
            windowHash = (windowHash * BASE + text.charAt(i)) % MOD;
        }
        for (int start = 0; ; start++) {
            // Equal hashes might be a collision, so confirm by comparing the text.
            if (windowHash == patternHash && text.startsWith(pattern, start)) {
                return start;
            }
            if (start + m >= n) {
                return -1;
            }
            // Slide the window: drop text[start], add text[start + m].
            windowHash = (windowHash - text.charAt(start) * highPower % MOD + MOD) % MOD;
            windowHash = (windowHash * BASE + text.charAt(start + m)) % MOD;
        }
    }

    /** O(n*m): compare at every start position. */
    public static int bruteForce(String text, String pattern) {
        for (int start = 0; start + pattern.length() <= text.length(); start++) {
            if (text.startsWith(pattern, start)) {
                return start;
            }
        }
        return -1;
    }
}
