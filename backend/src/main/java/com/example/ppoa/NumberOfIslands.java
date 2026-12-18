package com.example.ppoa;

import java.util.ArrayDeque;
import java.util.Deque;

/** PP-004: count 4-connected components of '1' cells. */
public final class NumberOfIslands {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private NumberOfIslands() {}

    /** Iterative BFS flood fill on a copy of the grid: O(R*C) time and space. */
    public static int solve(char[][] grid) {
        int rows = grid.length;
        if (rows == 0) {
            return 0;
        }
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1' && !visited[r][c]) {
                    count++;
                    flood(grid, visited, r, c);
                }
            }
        }
        return count;
    }

    private static void flood(char[][] grid, boolean[][] visited, int startR, int startC) {
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {startR, startC});
        visited[startR][startC] = true;
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] d : DIRS) {
                int nr = cell[0] + d[0];
                int nc = cell[1] + d[1];
                if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length
                        && grid[nr][nc] == '1' && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    queue.add(new int[] {nr, nc});
                }
            }
        }
    }
}
