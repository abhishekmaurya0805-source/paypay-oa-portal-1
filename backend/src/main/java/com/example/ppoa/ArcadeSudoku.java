package com.example.ppoa;

/** Arcade Intro: is a completely filled 9x9 grid a valid sudoku solution? */
public final class ArcadeSudoku {
    private ArcadeSudoku() {}

    public static boolean sudoku(int[][] grid) {
        // check 9 rows, 9 columns and 9 boxes
        for (int i = 0; i < 9; i++) {
            boolean[] rowSeen = new boolean[10];
            boolean[] colSeen = new boolean[10];
            boolean[] boxSeen = new boolean[10];
            for (int j = 0; j < 9; j++) {
                if (!mark(rowSeen, grid[i][j])) {
                    return false;
                }
                if (!mark(colSeen, grid[j][i])) {
                    return false;
                }
                // box i starts at (i/3*3, i%3*3); j walks its 9 cells
                int boxValue = grid[(i / 3) * 3 + j / 3][(i % 3) * 3 + j % 3];
                if (!mark(boxSeen, boxValue)) {
                    return false;
                }
            }
        }
        return true;
    }

    /** Returns false if value is outside 1..9 or already seen. */
    private static boolean mark(boolean[] seen, int value) {
        if (value < 1 || value > 9 || seen[value]) {
            return false;
        }
        seen[value] = true;
        return true;
    }
}
