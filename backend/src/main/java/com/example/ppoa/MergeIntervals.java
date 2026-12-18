package com.example.ppoa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/** PP-003: merge overlapping closed intervals. */
public final class MergeIntervals {
    private MergeIntervals() {}

    /** Sort by start then sweep: O(n log n) time, O(n) space. Touching intervals merge. */
    public static int[][] solve(int[][] intervals) {
        if (intervals.length == 0) {
            return new int[0][];
        }
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));
        List<int[]> merged = new ArrayList<>();
        int[] current = sorted[0].clone();
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= current[1]) {
                current[1] = Math.max(current[1], sorted[i][1]);
            } else {
                merged.add(current);
                current = sorted[i].clone();
            }
        }
        merged.add(current);
        return merged.toArray(new int[0][]);
    }
}
