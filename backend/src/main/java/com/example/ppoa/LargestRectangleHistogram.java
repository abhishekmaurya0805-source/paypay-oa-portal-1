package com.example.ppoa;

import java.util.ArrayDeque;
import java.util.Deque;

/** PP-045: area of the largest rectangle inside a histogram with bars of width 1. */
public final class LargestRectangleHistogram {
    private LargestRectangleHistogram() {}

    public static long solve(int[] heights) {
        // The stack keeps indexes of bars with increasing heights.
        Deque<Integer> stack = new ArrayDeque<>();
        long best = 0;
        for (int i = 0; i <= heights.length; i++) {
            int current = i == heights.length ? 0 : heights[i]; // height 0 flushes the stack
            while (!stack.isEmpty() && heights[stack.peek()] >= current) {
                int height = heights[stack.pop()];
                // The bar's rectangle spans from just after the new stack top to i - 1.
                int left = stack.isEmpty() ? 0 : stack.peek() + 1;
                long width = i - left;
                best = Math.max(best, height * width);
            }
            stack.push(i);
        }
        return best;
    }

    /** O(n^2): for each bar, extend left and right while bars are at least as tall. */
    public static long bruteForce(int[] heights) {
        long best = 0;
        for (int i = 0; i < heights.length; i++) {
            int left = i;
            while (left > 0 && heights[left - 1] >= heights[i]) {
                left--;
            }
            int right = i;
            while (right < heights.length - 1 && heights[right + 1] >= heights[i]) {
                right++;
            }
            best = Math.max(best, (long) heights[i] * (right - left + 1));
        }
        return best;
    }
}
