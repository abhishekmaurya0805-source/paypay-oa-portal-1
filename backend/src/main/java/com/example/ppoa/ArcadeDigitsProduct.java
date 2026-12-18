package com.example.ppoa;

/** Arcade Intro: smallest positive integer whose digits multiply to the given product. */
public final class ArcadeDigitsProduct {
    private ArcadeDigitsProduct() {}

    /** Returns -1 when no such number exists. Expects 0 <= product <= 600. */
    public static int solve(int product) {
        if (product == 0) {
            return 10; // 1 * 0 = 0 and nothing smaller works
        }
        if (product == 1) {
            return 1;
        }
        // Divide by the biggest digits first: fewer digits means a smaller number.
        String result = "";
        for (int digit = 9; digit >= 2; digit--) {
            while (product % digit == 0) {
                result = digit + result; // putting big digits at the back keeps digits ascending
                product /= digit;
            }
        }
        // If something is left over, it has a prime factor above 7 and cannot be built from digits.
        if (product != 1) {
            return -1;
        }
        return Integer.parseInt(result);
    }
}
