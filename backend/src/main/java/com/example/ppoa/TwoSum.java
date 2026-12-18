package com.example.ppoa;

import java.util.HashMap;
import java.util.Map;

/** PP-001: indices of two numbers adding to a target. */
public final class TwoSum {
    private TwoSum() {}

    /** O(n) time, O(n) space: remember each value's index, look up the complement. */
    public static int[] solve(int[] nums, int target) {
        Map<Long, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer j = seen.get((long) target - nums[i]);
            if (j != null) {
                return new int[] {j, i};
            }
            seen.put((long) nums[i], i);
        }
        throw new IllegalArgumentException("no solution");
    }

    /** O(n^2) time, O(1) space reference implementation. */
    public static int[] bruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if ((long) nums[i] + nums[j] == target) {
                    return new int[] {i, j};
                }
            }
        }
        throw new IllegalArgumentException("no solution");
    }
}
