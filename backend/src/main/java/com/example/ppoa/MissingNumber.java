package com.example.ppoa;

import java.util.HashSet;
import java.util.Set;

/** PP-015: array holds n distinct numbers from 0..n; find the one missing. */
public final class MissingNumber {
    private MissingNumber() {}

    /** Expected sum 0+1+...+n minus the actual sum is the missing number. O(n) time, O(1) space. */
    public static int solve(int[] nums) {
        long n = nums.length;
        long expected = n * (n + 1) / 2;
        long actual = 0;
        for (int value : nums) {
            actual += value;
        }
        return (int) (expected - actual);
    }

    /** Put everything in a set, then test 0..n. O(n) time and space. */
    public static int bruteForce(int[] nums) {
        Set<Integer> present = new HashSet<>();
        for (int value : nums) {
            present.add(value);
        }
        for (int candidate = 0; candidate <= nums.length; candidate++) {
            if (!present.contains(candidate)) {
                return candidate;
            }
        }
        throw new IllegalArgumentException("no missing number");
    }
}
