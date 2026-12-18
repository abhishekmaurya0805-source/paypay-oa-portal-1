package com.example.ppoa;

/** PP-024: length of the longest common subsequence of two strings. */
public final class LongestCommonSubsequence {
    private LongestCommonSubsequence() {}

    /** dp[i][j] = LCS length of the first i chars of a and the first j chars of b. O(n*m). */
    public static int solve(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1; // extend the match
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]); // skip one char
                }
            }
        }
        return dp[a.length()][b.length()];
    }

    /** Plain recursion without memory. O(2^(n+m)). Only for tiny inputs. */
    public static int bruteForce(String a, String b) {
        return recurse(a, b, 0, 0);
    }

    private static int recurse(String a, String b, int i, int j) {
        if (i == a.length() || j == b.length()) {
            return 0;
        }
        if (a.charAt(i) == b.charAt(j)) {
            return 1 + recurse(a, b, i + 1, j + 1);
        }
        return Math.max(recurse(a, b, i + 1, j), recurse(a, b, i, j + 1));
    }
}
