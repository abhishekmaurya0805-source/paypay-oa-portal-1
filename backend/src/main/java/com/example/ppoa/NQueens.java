package com.example.ppoa;

/** PP-043: count the ways to place n queens on an n x n board with no attacks. */
public final class NQueens {
    private NQueens() {}

    public static int count(int n) {
        if (n <= 0) {
            return 0;
        }
        return place(0, n, new boolean[n], new boolean[2 * n], new boolean[2 * n]);
    }

    /** Places one queen per row; row is the row we are filling now. */
    private static int place(int row, int n, boolean[] cols, boolean[] diag, boolean[] antiDiag) {
        if (row == n) {
            return 1; // all rows filled: one valid arrangement
        }
        int total = 0;
        for (int col = 0; col < n; col++) {
            int d = row - col + n; // cells on the same "\" diagonal share row - col
            int a = row + col; // cells on the same "/" diagonal share row + col
            if (cols[col] || diag[d] || antiDiag[a]) {
                continue; // attacked square
            }
            cols[col] = true;
            diag[d] = true;
            antiDiag[a] = true;
            total += place(row + 1, n, cols, diag, antiDiag);
            cols[col] = false; // undo (backtrack)
            diag[d] = false;
            antiDiag[a] = false;
        }
        return total;
    }
}
