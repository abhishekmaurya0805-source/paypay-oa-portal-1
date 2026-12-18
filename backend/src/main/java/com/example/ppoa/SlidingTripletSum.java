package com.example.ppoa;

/** PP-031: for each index, sum of the element and its two neighbours (missing neighbours count as 0). */
public final class SlidingTripletSum {
    private SlidingTripletSum() {}

    /** One pass; treat out-of-range positions as 0. O(n). */
    public static int[] solve(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            int left = (i > 0) ? nums[i - 1] : 0;
            int right = (i < n - 1) ? nums[i + 1] : 0;
            result[i] = left + nums[i] + right;
        }
        return result;
    }

    /** Loop over offsets -1..1 for each index with a bounds check. Same O(n), just less direct. */
    public static int[] bruteForce(int[] nums) {
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i - 1; j <= i + 1; j++) {
                if (j >= 0 && j < nums.length) {
                    sum += nums[j];
                }
            }
            result[i] = sum;
        }
        return result;
    }
}
