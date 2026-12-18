package com.example.ppoa;

/** Arcade Intro: sum cells that are not at or below a 0 in the same column. */
public final class ArcadeMatrixElementsSum {
    private ArcadeMatrixElementsSum() {}

    public static int matrixElementsSum(int[][] matrix) {
        int total = 0;
        int cols = matrix[0].length;
        for (int c = 0; c < cols; c++) {
            // walk down the column; stop at the first 0
            for (int r = 0; r < matrix.length; r++) {
                if (matrix[r][c] == 0) {
                    break;
                }
                total += matrix[r][c];
            }
        }
        return total;
    }
}
