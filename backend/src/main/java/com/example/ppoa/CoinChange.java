package com.example.ppoa;

import java.util.Arrays;

/** PP-006: fewest coins summing to an amount, or -1. */
public final class CoinChange {
    private CoinChange() {}

    /** Bottom-up DP: O(amount * coins) time, O(amount) space. */
    public static int solve(int[] coins, int amount) {
        if (amount < 0) {
            return -1;
        }
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1); // sentinel for "unreachable"
        dp[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin > 0 && coin <= a) {
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    /** Exponential recursion; only for small cross-check inputs. */
    public static int bruteForce(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }
        int best = Integer.MAX_VALUE;
        for (int coin : coins) {
            if (coin > 0 && coin <= amount) {
                int sub = bruteForce(coins, amount - coin);
                if (sub >= 0) {
                    best = Math.min(best, sub + 1);
                }
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
