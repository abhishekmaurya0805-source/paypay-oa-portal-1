package com.example.ppoa;

/** PP-048: sum of an integer array; null or empty gives 0. */
public final class ArraySum {
    private ArraySum() {}

    /** Uses long so large inputs do not overflow int. */
    public static long solve(int[] nums) {
        if (nums == null) {
            return 0;
        }
        long total = 0;
        for (int x : nums) {
            total += x;
        }
        return total;
    }
}
