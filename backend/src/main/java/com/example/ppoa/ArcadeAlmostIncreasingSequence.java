package com.example.ppoa;

/** Arcade Intro: almostIncreasingSequence. */
public final class ArcadeAlmostIncreasingSequence {
    private ArcadeAlmostIncreasingSequence() {}

    /** True if removing at most one element makes the sequence strictly increasing. */
    public static boolean almostIncreasingSequence(int[] sequence) {
        int violations = 0;
        for (int i = 1; i < sequence.length; i++) {
            // A violation: this element is not bigger than the one before it
            if (sequence[i] <= sequence[i - 1]) {
                violations++;
                if (violations > 1) {
                    return false;
                }
                // Try removing sequence[i - 1]: needs sequence[i] > sequence[i - 2]
                // Try removing sequence[i]: needs sequence[i + 1] > sequence[i - 1]
                boolean canRemovePrevious = i < 2 || sequence[i] > sequence[i - 2];
                boolean canRemoveCurrent = i + 1 >= sequence.length || sequence[i + 1] > sequence[i - 1];
                if (!canRemovePrevious && !canRemoveCurrent) {
                    return false;
                }
            }
        }
        return true;
    }
}
