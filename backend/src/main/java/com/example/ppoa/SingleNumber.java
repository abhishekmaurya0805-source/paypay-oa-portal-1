package com.example.ppoa;

import java.util.HashMap;
import java.util.Map;

/** PP-011: the element appearing once when all others appear twice. */
public final class SingleNumber {
    private SingleNumber() {}

    /** XOR cancels pairs: O(n) time, O(1) space. */
    public static int solve(int[] nums) {
        int x = 0;
        for (int n : nums) {
            x ^= n;
        }
        return x;
    }

    /** HashMap counting reference: O(n) time, O(n) space. */
    public static int bruteForce(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int n : nums) {
            counts.merge(n, 1, Integer::sum);
        }
        return counts.entrySet().stream().filter(e -> e.getValue() == 1).findFirst().orElseThrow().getKey();
    }
}
