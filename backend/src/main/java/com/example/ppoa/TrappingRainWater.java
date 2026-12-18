package com.example.ppoa;

/** PP-047: how much rain water is held between bars of given heights. */
public final class TrappingRainWater {
    private TrappingRainWater() {}

    /** Two pointers, O(n) time, O(1) space. */
    public static int solve(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0; // tallest bar seen so far from the left
        int rightMax = 0; // tallest bar seen so far from the right
        int water = 0;
        while (left < right) {
            // The shorter side decides the water level, so move that side.
            if (height[left] < height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }

    /** O(n^2): water above a bar = min(tallest left, tallest right) - bar. */
    public static int bruteForce(int[] height) {
        int water = 0;
        for (int i = 0; i < height.length; i++) {
            int leftMax = 0;
            for (int j = 0; j <= i; j++) {
                leftMax = Math.max(leftMax, height[j]);
            }
            int rightMax = 0;
            for (int j = i; j < height.length; j++) {
                rightMax = Math.max(rightMax, height[j]);
            }
            water += Math.min(leftMax, rightMax) - height[i];
        }
        return water;
    }
}
