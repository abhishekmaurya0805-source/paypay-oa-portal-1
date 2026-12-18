package com.example.ppoa;

import java.util.Arrays;

/** PP-166: sort the leftmost column by the weight of each bouncing diagonal (ties: smaller value first). */
public final class BouncingDiagonals {
    private BouncingDiagonals() {}

    /** Walk every diagonal once (n cells each), then sort n pairs. O(n^2) time, O(n) extra space. */
    public static int[] solve(int[][] matrix) {
        int n = matrix.length;
        int[][] items = new int[n][2]; // {weight, leftmost value}
        for (int startRow = 0; startRow < n; startRow++) {
            items[startRow][0] = weightOfDiagonal(matrix, startRow);
            items[startRow][1] = matrix[startRow][0];
        }
        Arrays.sort(items, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = items[i][1];
        }
        return result;
    }

    /** Starts at (startRow, 0), moves up-right, and turns around at the top or bottom edge. */
    static int weightOfDiagonal(int[][] matrix, int startRow) {
        int n = matrix.length;
        int row = startRow;
        int direction = -1; // -1 = going up, +1 = going down
        int weight = matrix[row][0];
        for (int col = 1; col < n; col++) {
            int nextRow = row + direction;
            if (nextRow < 0) { // bounced off the top: now go down
                direction = 1;
                nextRow = Math.min(n - 1, 1);
            } else if (nextRow >= n) { // bounced off the bottom: now go up
                direction = -1;
                nextRow = Math.max(0, n - 2);
            }
            row = nextRow;
            weight += matrix[row][col];
        }
        return weight;
    }
}
