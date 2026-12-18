package com.example.ppoa;

/** Arcade Intro: do two chess cells have the same color? */
public final class ArcadeChessBoardCellColor {
    private ArcadeChessBoardCellColor() {}

    /** Cells look like "A1". Same color exactly when (column + row) has the same parity for both. */
    public static boolean solve(String cell1, String cell2) {
        // Step 1: turn the letter into a column number 0..7 and the digit into a row number 0..7.
        int col1 = cell1.charAt(0) - 'A';
        int row1 = cell1.charAt(1) - '1';
        int col2 = cell2.charAt(0) - 'A';
        int row2 = cell2.charAt(1) - '1';
        // Step 2: a cell is "even" or "odd" depending on column + row.
        boolean firstIsEven = (col1 + row1) % 2 == 0;
        boolean secondIsEven = (col2 + row2) % 2 == 0;
        // Step 3: same parity means same color.
        return firstIsEven == secondIsEven;
    }
}
