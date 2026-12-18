package com.example.ppoa;

import java.util.ArrayList;
import java.util.List;

/** PP-038: length of the longest strictly increasing subsequence. */
public final class LongestIncreasingSubsequence {
    private LongestIncreasingSubsequence() {}

    /** O(n^2) DP: best[i] = longest increasing subsequence that ENDS at index i. */
    public static int solve(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int[] best = new int[nums.length];
        int answer = 1;
        for (int i = 0; i < nums.length; i++) {
            best[i] = 1; // the element alone
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) { // we can extend the sequence ending at j
                    best[i] = Math.max(best[i], best[j] + 1);
                }
            }
            answer = Math.max(answer, best[i]);
        }
        return answer;
    }

    /**
     * O(n log n): tails.get(k) = smallest possible last value of an increasing
     * subsequence of length k+1. The list stays sorted, so we can binary search it.
     */
    public static int solveFast(int[] nums) {
        List<Integer> tails = new ArrayList<>();
        for (int x : nums) {
            int low = 0;
            int high = tails.size();
            while (low < high) { // find first tail >= x
                int mid = (low + high) / 2;
                if (tails.get(mid) < x) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            if (low == tails.size()) {
                tails.add(x); // x extends the longest sequence so far
            } else {
                tails.set(low, x); // x gives a smaller tail for that length
            }
        }
        return tails.size();
    }
}
