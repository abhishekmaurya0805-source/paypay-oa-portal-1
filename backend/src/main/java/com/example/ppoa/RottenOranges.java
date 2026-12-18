package com.example.ppoa;

import java.util.ArrayDeque;
import java.util.Queue;

/** PP-026: minutes until all fresh oranges rot (grid: 0 empty, 1 fresh, 2 rotten), or -1. */
public final class RottenOranges {
    private RottenOranges() {}

    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    /** Multi-source BFS: all rotten oranges start in the queue; each BFS level is one minute. O(rows*cols). */
    public static int solve(int[][] input) {
        int rows = input.length;
        if (rows == 0) {
            return 0;
        }
        int cols = input[0].length;
        int[][] grid = new int[rows][];
        for (int r = 0; r < rows; r++) {
            grid[r] = input[r].clone(); // do not modify the caller's grid
        }
        Queue<int[]> queue = new ArrayDeque<>();
        int fresh = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.add(new int[] {r, c});
                } else if (grid[r][c] == 1) {
                    fresh++;
                }
            }
        }
        int minutes = 0;
        while (!queue.isEmpty() && fresh > 0) {
            int levelSize = queue.size();
            for (int k = 0; k < levelSize; k++) {
                int[] cell = queue.poll();
                for (int[] d : DIRECTIONS) {
                    int nr = cell[0] + d[0];
                    int nc = cell[1] + d[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2; // rots now
                        fresh--;
                        queue.add(new int[] {nr, nc});
                    }
                }
            }
            minutes++;
        }
        return fresh == 0 ? minutes : -1;
    }

    /** Simulate minute by minute, rescanning the whole grid each time. O((rows*cols)^2) worst case. */
    public static int bruteForce(int[][] input) {
        int rows = input.length;
        if (rows == 0) {
            return 0;
        }
        int cols = input[0].length;
        int[][] grid = new int[rows][];
        for (int r = 0; r < rows; r++) {
            grid[r] = input[r].clone();
        }
        int minutes = 0;
        while (true) {
            java.util.List<int[]> toRot = new java.util.ArrayList<>();
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (grid[r][c] != 1) {
                        continue;
                    }
                    for (int[] d : DIRECTIONS) {
                        int nr = r + d[0];
                        int nc = c + d[1];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 2) {
                            toRot.add(new int[] {r, c});
                            break;
                        }
                    }
                }
            }
            if (toRot.isEmpty()) {
                break;
            }
            for (int[] cell : toRot) {
                grid[cell[0]][cell[1]] = 2;
            }
            minutes++;
        }
        for (int[] row : grid) {
            for (int v : row) {
                if (v == 1) {
                    return -1;
                }
            }
        }
        return minutes;
    }
}
