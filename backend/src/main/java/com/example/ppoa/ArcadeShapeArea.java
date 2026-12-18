package com.example.ppoa;

/** Arcade Intro: area of the n-th "diamond" polygon (1, 5, 13, 25, ...). */
public final class ArcadeShapeArea {
    private ArcadeShapeArea() {}

    public static int shapeArea(int n) {
        // start with one cell, then add a ring of 4*(k-1) cells for each size k = 2..n
        int area = 1;
        for (int k = 2; k <= n; k++) {
            area += 4 * (k - 1);
        }
        return area;
    }
}
