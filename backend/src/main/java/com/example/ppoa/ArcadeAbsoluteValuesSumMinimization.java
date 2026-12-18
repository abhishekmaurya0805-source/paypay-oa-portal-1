package com.example.ppoa;

/** Arcade Intro: absoluteValuesSumMinimization. */
public final class ArcadeAbsoluteValuesSumMinimization {
    private ArcadeAbsoluteValuesSumMinimization() {}

    /** Input is sorted. The median minimizes the sum of distances; pick the lower median on ties. */
    public static int absoluteValuesSumMinimization(int[] a) {
        // Step 1: the lower middle index of a sorted array
        int middle = (a.length - 1) / 2;
        // Step 2: that element is the answer
        return a[middle];
    }
}
