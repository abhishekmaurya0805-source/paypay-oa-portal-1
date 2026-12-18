package com.example.ppoa;

/**
 * PP-034: Tetris drop and row completion.
 *
 * <p>Spec (our own): the grid is rows x cols of 0 (empty) / 1 (filled); row 0 is the top. The piece
 * is a solid 3x3 block. Dropping it at column c covers columns c..c+2 and falls straight down
 * until it rests on a filled cell or the floor. The drop "completes a row" if, after landing, at
 * least one of the 3 rows it occupies is entirely filled. Return the smallest valid c (0..cols-3)
 * whose drop completes a row, otherwise -1. A drop that does not fit (it would stick out of the
 * top) is invalid and ignored.
 */
public final class TetrisDrop {
    private TetrisDrop() {}

    private static final int SIZE = 3;

    public static int solve(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        for (int c = 0; c + SIZE <= cols; c++) {
            // find the highest filled cell under the piece (rows if the columns are empty)
            int highestFilled = rows;
            for (int col = c; col < c + SIZE; col++) {
                for (int r = 0; r < rows; r++) {
                    if (grid[r][col] == 1) {
                        highestFilled = Math.min(highestFilled, r);
                        break;
                    }
                }
            }
            int bottomRow = highestFilled - 1; // the piece rests just above it
            int topRow = bottomRow - SIZE + 1;
            if (topRow < 0) {
                continue; // does not fit
            }
            for (int r = topRow; r <= bottomRow; r++) {
                if (rowCompleteWith(grid[r], c)) {
                    return c;
                }
            }
        }
        return -1;
    }

    /** True if every cell outside columns c..c+2 is already filled (the piece fills the rest). */
    private static boolean rowCompleteWith(int[] row, int c) {
        for (int col = 0; col < row.length; col++) {
            boolean coveredByPiece = col >= c && col < c + SIZE;
            if (!coveredByPiece && row[col] == 0) {
                return false;
            }
        }
        return true;
    }

    /** Actually place the piece on a copy of the grid and scan all rows for a full one. */
    public static int bruteForce(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        for (int c = 0; c + SIZE <= cols; c++) {
            int[][] copy = new int[rows][];
            for (int r = 0; r < rows; r++) {
                copy[r] = grid[r].clone();
            }
            // lower the piece one row at a time while the next position is free
            int top = -1; // -1 = not yet on the grid
            while (top + 1 + SIZE <= rows && free(copy, top + 1, c)) {
                top++;
            }
            if (top < 0) {
                continue;
            }
            for (int r = top; r < top + SIZE; r++) {
                for (int col = c; col < c + SIZE; col++) {
                    copy[r][col] = 1;
                }
            }
            for (int r = top; r < top + SIZE; r++) {
                boolean full = true;
                for (int v : copy[r]) {
                    if (v == 0) {
                        full = false;
                    }
                }
                if (full) {
                    return c;
                }
            }
        }
        return -1;
    }

    private static boolean free(int[][] grid, int top, int c) {
        for (int r = top; r < top + SIZE; r++) {
            for (int col = c; col < c + SIZE; col++) {
                if (grid[r][col] == 1) {
                    return false;
                }
            }
        }
        return true;
    }
}
