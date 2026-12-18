package com.example.ppoa;

import java.util.HashMap;
import java.util.Map;

/** PP-033: count pairs (i <= j) whose sum is a power of two. */
public final class PowerOfTwoPairs {
    private PowerOfTwoPairs() {}

    /**
     * For each j, look for earlier-or-equal partners: for every power p, count how many
     * values equal p - nums[j]. The current value is inserted first so i == j is counted.
     * O(n * 33) time, O(n) space.
     */
    public static long solve(int[] nums) {
        Map<Long, Integer> seen = new HashMap<>();
        long pairs = 0;
        for (int value : nums) {
            seen.merge((long) value, 1, Integer::sum);
            for (int bit = 0; bit <= 32; bit++) { // sums of two ints are below 2^32
                long power = 1L << bit;
                pairs += seen.getOrDefault(power - value, 0);
            }
        }
        return pairs;
    }

    /** Check every pair directly. O(n^2). */
    public static long bruteForce(int[] nums) {
        long pairs = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                long sum = (long) nums[i] + nums[j];
                if (sum > 0 && (sum & (sum - 1)) == 0) {
                    pairs++;
                }
            }
        }
        return pairs;
    }
}
