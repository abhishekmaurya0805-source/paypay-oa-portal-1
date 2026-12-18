package com.example.ppoa;

/** Arcade Intro: for every cell, count mines among its (up to) 8 neighbours. */
public final class ArcadeMinesweeper {
    private ArcadeMinesweeper() {}

    public static int[][] minesweeper(boolean[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] result = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int count = 0;
                // look at the 3x3 block around (r, c)
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) {
                            continue; // skip the cell itself
                        }
                        int nr = r + dr;
                        int nc = c + dc;
                        boolean inside = nr >= 0 && nr < rows && nc >= 0 && nc < cols;
                        if (inside && matrix[nr][nc]) {
                            count++;
                        }
                    }
                }
                result[r][c] = count;
            }
        }
        return result;
    }
}
