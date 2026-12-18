package com.example.ppoa;

/** PP-044: fill a 9x9 Sudoku board ('.' = empty) using backtracking. */
public final class SudokuSolver {
    private SudokuSolver() {}

    /** Solves the board in place. Returns false (board unchanged) if no solution exists. */
    public static boolean solve(char[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] != '.') {
                    continue;
                }
                // First empty cell: try every digit.
                for (char digit = '1'; digit <= '9'; digit++) {
                    if (isSafe(board, row, col, digit)) {
                        board[row][col] = digit;
                        if (solve(board)) {
                            return true;
                        }
                        board[row][col] = '.'; // wrong guess, undo it
                    }
                }
                return false; // no digit fits here, so an earlier guess was wrong
            }
        }
        return true; // no empty cell left
    }

    private static boolean isSafe(char[][] board, int row, int col, char digit) {
        int boxRow = row / 3 * 3;
        int boxCol = col / 3 * 3;
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == digit || board[i][col] == digit
                    || board[boxRow + i / 3][boxCol + i % 3] == digit) {
                return false;
            }
        }
        return true;
    }
}
