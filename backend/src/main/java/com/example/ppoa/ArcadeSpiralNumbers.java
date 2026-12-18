package com.example.ppoa;

/** Arcade Intro: fill an n x n grid with 1..n*n in a clockwise spiral. */
public final class ArcadeSpiralNumbers {
    private ArcadeSpiralNumbers() {}

    public static int[][] spiralNumbers(int n) {
        int[][] grid = new int[n][n];
        // directions: right, down, left, up
        int[] dRow = {0, 1, 0, -1};
        int[] dCol = {1, 0, -1, 0};
        int row = 0;
        int col = 0;
        int dir = 0;
        for (int value = 1; value <= n * n; value++) {
            grid[row][col] = value;
            int nextRow = row + dRow[dir];
            int nextCol = col + dCol[dir];
            boolean blocked = nextRow < 0 || nextRow >= n || nextCol < 0 || nextCol >= n
                    || grid[nextRow][nextCol] != 0;
            if (blocked) {
                dir = (dir + 1) % 4; // turn clockwise
                nextRow = row + dRow[dir];
                nextCol = col + dCol[dir];
            }
            row = nextRow;
            col = nextCol;
        }
        return grid;
    }
}
