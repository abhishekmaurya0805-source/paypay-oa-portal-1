package com.example.ppoa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * PP-051: merge overlapping intervals {start, end, priority}.
 *
 * <p>Spec: intervals are closed, so [1,3] and [3,5] touch and ARE merged, while
 * [1,3] and [4,5] are not. A merged interval takes the smallest start, the largest
 * end and the highest priority of its members. Output is sorted by start.
 */
public final class MergeIntervalsWithPriority {
    private MergeIntervalsWithPriority() {}

    public static int[][] solve(int[][] intervals) {
        if (intervals.length == 0) {
            return new int[0][];
        }
        int[][] sorted = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            if (intervals[i][0] > intervals[i][1]) {
                throw new IllegalArgumentException("start > end");
            }
            sorted[i] = intervals[i].clone(); // copy so we never change the caller's data
        }
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] current = sorted[0];
        for (int i = 1; i < sorted.length; i++) {
            int[] next = sorted[i];
            if (next[0] <= current[1]) { // overlaps or touches the current block
                current[1] = Math.max(current[1], next[1]);
                current[2] = Math.max(current[2], next[2]);
            } else {
                merged.add(current);
                current = next;
            }
        }
        merged.add(current);
        return merged.toArray(new int[0][]);
    }
}
