package com.example.ppoa;

/** Arcade Intro: arrayChange. */
public final class ArcadeArrayChange {
    private ArcadeArrayChange() {}

    /** Minimum number of +1 moves so the array becomes strictly increasing. */
    public static int arrayChange(int[] inputArray) {
        int moves = 0;
        int previous = inputArray[0];
        for (int i = 1; i < inputArray.length; i++) {
            int current = inputArray[i];
            // Must be at least previous + 1; raise it by the smallest amount needed
            if (current <= previous) {
                int needed = previous + 1 - current;
                moves += needed;
                current = previous + 1;
            }
            previous = current;
        }
        return moves;
    }
}
