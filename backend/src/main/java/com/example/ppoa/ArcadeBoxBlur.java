package com.example.ppoa;

/** Arcade Intro: boxBlur. */
public final class ArcadeBoxBlur {
    private ArcadeBoxBlur() {}

    /** Each output pixel is the floored average of a 3x3 block; output is 2 smaller each way. */
    public static int[][] boxBlur(int[][] image) {
        int rows = image.length - 2;
        int cols = image[0].length - 2;
        int[][] result = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // Sum the 3x3 block whose top-left corner is (r, c)
                int sum = 0;
                for (int dr = 0; dr < 3; dr++) {
                    for (int dc = 0; dc < 3; dc++) {
                        sum += image[r + dr][c + dc];
                    }
                }
                result[r][c] = sum / 9; // integer division floors (values are non-negative)
            }
        }
        return result;
    }
}
