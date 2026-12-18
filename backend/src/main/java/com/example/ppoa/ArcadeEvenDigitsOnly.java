package com.example.ppoa;

/** Arcade Intro: are all digits of n even? */
public final class ArcadeEvenDigitsOnly {
    private ArcadeEvenDigitsOnly() {}

    public static boolean solve(int n) {
        while (n > 0) {
            int lastDigit = n % 10;
            if (lastDigit % 2 != 0) {
                return false;
            }
            n /= 10;
        }
        return true;
    }
}
