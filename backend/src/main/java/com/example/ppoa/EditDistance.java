package com.example.ppoa;

/** PP-037: minimum insert/delete/replace operations to turn one string into another. */
public final class EditDistance {
    private EditDistance() {}

    /** dp[i][j] = edits needed to turn first i chars of a into first j chars of b. */
    public static int solve(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) {
            dp[i][0] = i; // delete all i characters
        }
        for (int j = 0; j <= b.length(); j++) {
            dp[0][j] = j; // insert all j characters
        }
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1]; // last characters match: no cost
                } else {
                    int replace = dp[i - 1][j - 1];
                    int delete = dp[i - 1][j];
                    int insert = dp[i][j - 1];
                    dp[i][j] = 1 + Math.min(replace, Math.min(delete, insert));
                }
            }
        }
        return dp[a.length()][b.length()];
    }

    /** Plain recursion, exponential time. Only for tiny inputs. */
    public static int bruteForce(String a, String b) {
        return recurse(a, b, a.length(), b.length());
    }

    private static int recurse(String a, String b, int i, int j) {
        if (i == 0) {
            return j;
        }
        if (j == 0) {
            return i;
        }
        if (a.charAt(i - 1) == b.charAt(j - 1)) {
            return recurse(a, b, i - 1, j - 1);
        }
        return 1 + Math.min(recurse(a, b, i - 1, j - 1),
                Math.min(recurse(a, b, i - 1, j), recurse(a, b, i, j - 1)));
    }
}
