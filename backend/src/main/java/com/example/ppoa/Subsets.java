package com.example.ppoa;

import java.util.ArrayList;
import java.util.List;

/** PP-010: all subsets of distinct integers (the power set). */
public final class Subsets {
    private Subsets() {}

    /** Backtracking: O(n * 2^n) time and output size. */
    public static List<List<Integer>> solve(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, int start, List<Integer> path, List<List<Integer>> out) {
        out.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            backtrack(nums, i + 1, path, out);
            path.remove(path.size() - 1);
        }
    }
}
