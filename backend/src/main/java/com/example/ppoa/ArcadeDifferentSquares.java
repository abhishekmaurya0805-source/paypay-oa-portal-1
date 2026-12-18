package com.example.ppoa;

import java.util.HashSet;
import java.util.Set;

/** Arcade Intro: count distinct 2x2 squares inside a matrix. */
public final class ArcadeDifferentSquares {
    private ArcadeDifferentSquares() {}

    /** Slide a 2x2 window over the matrix, store each square as text, count unique texts. */
    public static int solve(int[][] matrix) {
        Set<String> squares = new HashSet<>();
        for (int row = 0; row + 1 < matrix.length; row++) {
            for (int col = 0; col + 1 < matrix[row].length; col++) {
                String key = matrix[row][col] + "," + matrix[row][col + 1] + ","
                        + matrix[row + 1][col] + "," + matrix[row + 1][col + 1];
                squares.add(key); // a set ignores duplicates for us
            }
        }
        return squares.size();
    }
}
