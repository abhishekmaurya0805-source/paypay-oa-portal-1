package com.example.ppoa;

/** Arcade Intro: adjacentElementsProduct. */
public final class ArcadeAdjacentElementsProduct {
    private ArcadeAdjacentElementsProduct() {}

    /** Largest product of two neighbouring elements. */
    public static int adjacentElementsProduct(int[] inputArray) {
        // Start with the first pair, then compare every other pair
        int best = inputArray[0] * inputArray[1];
        for (int i = 1; i < inputArray.length - 1; i++) {
            int product = inputArray[i] * inputArray[i + 1];
            if (product > best) {
                best = product;
            }
        }
        return best;
    }
}
