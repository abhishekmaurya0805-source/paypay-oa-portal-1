package com.example.ppoa;

/** Arcade Intro: avoidObstacles. */
public final class ArcadeAvoidObstacles {
    private ArcadeAvoidObstacles() {}

    /** Smallest jump length (starting from 0) that never lands on an obstacle. */
    public static int avoidObstacles(int[] inputArray) {
        // Step 1: the largest obstacle bounds how far we need to look
        int maxObstacle = 0;
        for (int obstacle : inputArray) {
            if (obstacle > maxObstacle) {
                maxObstacle = obstacle;
            }
        }
        // Step 2: try jump lengths 1, 2, 3, ...
        for (int jump = 1; jump <= maxObstacle; jump++) {
            boolean safe = true;
            for (int obstacle : inputArray) {
                // Landing spots are multiples of jump
                if (obstacle % jump == 0) {
                    safe = false;
                    break;
                }
            }
            if (safe) {
                return jump;
            }
        }
        // A jump past every obstacle always works
        return maxObstacle + 1;
    }
}
