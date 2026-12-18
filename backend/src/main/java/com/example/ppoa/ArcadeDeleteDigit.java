package com.example.ppoa;

/** Arcade Intro: largest number obtainable by deleting exactly one digit. */
public final class ArcadeDeleteDigit {
    private ArcadeDeleteDigit() {}

    /** Try deleting each digit in turn and keep the largest result. */
    public static int solve(int n) {
        String digits = String.valueOf(n);
        int best = 0;
        for (int skip = 0; skip < digits.length(); skip++) {
            // Build the number without the digit at position "skip".
            String without = digits.substring(0, skip) + digits.substring(skip + 1);
            int value = Integer.parseInt(without);
            if (value > best) {
                best = value;
            }
        }
        return best;
    }
}
