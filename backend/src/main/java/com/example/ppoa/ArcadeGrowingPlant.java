package com.example.ppoa;

/** Arcade Intro: days until a plant reaches a desired height. */
public final class ArcadeGrowingPlant {
    private ArcadeGrowingPlant() {}

    /** Plant grows upSpeed by day and shrinks downSpeed by night. Assumes upSpeed > downSpeed. */
    public static int solve(int upSpeed, int downSpeed, int desiredHeight) {
        int height = 0;
        int day = 0;
        while (true) {
            day++;
            height += upSpeed;            // daytime growth
            if (height >= desiredHeight) {
                return day;               // reached it during the day, night does not matter
            }
            height -= downSpeed;          // nighttime shrink
        }
    }
}
