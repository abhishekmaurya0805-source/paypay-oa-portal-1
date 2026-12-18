package com.example.ppoa;

/** Arcade Intro: remove every k-th element (1-based) from an array. */
public final class ArcadeExtractEachKth {
    private ArcadeExtractEachKth() {}

    public static int[] solve(int[] inputArray, int k) {
        int keepCount = 0;
        int[] kept = new int[inputArray.length];
        for (int i = 0; i < inputArray.length; i++) {
            int position = i + 1; // 1-based position
            if (position % k != 0) {
                kept[keepCount] = inputArray[i];
                keepCount++;
            }
        }
        // Copy into an array of the exact size.
        int[] result = new int[keepCount];
        for (int i = 0; i < keepCount; i++) {
            result[i] = kept[i];
        }
        return result;
    }
}
