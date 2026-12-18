package com.example.ppoa;

/** Arcade Intro: pick items (each at most once) to maximise value without exceeding capacity. */
public final class ArcadeKnapsackLight {
    private ArcadeKnapsackLight() {}

    public static int knapsackLight(int value1, int weight1, int value2, int weight2, int maxW) {
        boolean fit1 = weight1 <= maxW;
        boolean fit2 = weight2 <= maxW;
        // both items together
        if (weight1 + weight2 <= maxW) {
            return value1 + value2;
        }
        // otherwise at most one item can be taken
        int best = 0;
        if (fit1) {
            best = Math.max(best, value1);
        }
        if (fit2) {
            best = Math.max(best, value2);
        }
        return best;
    }
}
