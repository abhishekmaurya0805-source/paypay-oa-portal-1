package com.example.ppoa;

/** Arcade Intro: arrayMaximalAdjacentDifference. */
public final class ArcadeArrayMaximalAdjacentDifference {
    private ArcadeArrayMaximalAdjacentDifference() {}

    /** Largest absolute difference between two neighbouring elements. */
    public static int arrayMaximalAdjacentDifference(int[] inputArray) {
        int best = 0;
        for (int i = 0; i + 1 < inputArray.length; i++) {
            int difference = Math.abs(inputArray[i] - inputArray[i + 1]);
            if (difference > best) {
                best = difference;
            }
        }
        return best;
    }
}
