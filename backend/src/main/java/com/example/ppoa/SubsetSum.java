package com.example.ppoa;

/** PP-025: can some subset of non-negative numbers add up to the target. */
public final class SubsetSum {
    private SubsetSum() {}

    /** reachable[s] = true if some subset sums to s. O(n * target) time, O(target) space. */
    public static boolean solve(int[] nums, int target) {
        if (target < 0) {
            return false;
        }
        boolean[] reachable = new boolean[target + 1];
        reachable[0] = true; // empty subset
        for (int value : nums) {
            // go downward so each number is used at most once
            for (int sum = target; sum >= value; sum--) {
                if (reachable[sum - value]) {
                    reachable[sum] = true;
                }
            }
        }
        return reachable[target];
    }

    /** Try both choices (take / skip) for each number. O(2^n). */
    public static boolean bruteForce(int[] nums, int target) {
        return recurse(nums, 0, target);
    }

    private static boolean recurse(int[] nums, int index, int remaining) {
        if (remaining == 0) {
            return true;
        }
        if (index == nums.length || remaining < 0) {
            return false;
        }
        return recurse(nums, index + 1, remaining - nums[index]) || recurse(nums, index + 1, remaining);
    }
}
