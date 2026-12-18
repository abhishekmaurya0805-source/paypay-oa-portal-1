package com.example.ppoa;

/** Arcade Intro: arrayMaxConsecutiveSum. */
public final class ArcadeArrayMaxConsecutiveSum {
    private ArcadeArrayMaxConsecutiveSum() {}

    /** Largest sum of k consecutive elements (sliding window). */
    public static int arrayMaxConsecutiveSum(int[] inputArray, int k) {
        // Step 1: sum of the first window
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += inputArray[i];
        }
        int best = windowSum;
        // Step 2: slide right: add the new element, drop the oldest
        for (int i = k; i < inputArray.length; i++) {
            windowSum += inputArray[i] - inputArray[i - k];
            if (windowSum > best) {
                best = windowSum;
            }
        }
        return best;
    }
}
