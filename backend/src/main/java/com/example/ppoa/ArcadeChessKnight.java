package com.example.ppoa;

/** Arcade Intro: how many cells can a knight reach in one move? */
public final class ArcadeChessKnight {
    private ArcadeChessKnight() {}

    /** Try all 8 L-shaped jumps and count the ones that stay on the 8x8 board. */
    public static int solve(String cell) {
        int col = cell.charAt(0) - 'a';
        int row = cell.charAt(1) - '1';
        int[] colSteps = {1, 2, 2, 1, -1, -2, -2, -1};
        int[] rowSteps = {2, 1, -1, -2, -2, -1, 1, 2};
        int count = 0;
        for (int i = 0; i < 8; i++) {
            int newCol = col + colSteps[i];
            int newRow = row + rowSteps[i];
            // Keep the jump only if it lands inside the board.
            if (newCol >= 0 && newCol < 8 && newRow >= 0 && newRow < 8) {
                count++;
            }
        }
        return count;
    }
}
