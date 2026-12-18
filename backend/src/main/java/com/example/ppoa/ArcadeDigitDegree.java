package com.example.ppoa;

/** Arcade Intro: how many times can we replace a number by its digit sum before one digit is left. */
public final class ArcadeDigitDegree {
    private ArcadeDigitDegree() {}

    public static int solve(int n) {
        int steps = 0;
        // A number with two or more digits is at least 10.
        while (n >= 10) {
            int sum = 0;
            while (n > 0) {
                sum += n % 10; // last digit
                n /= 10;       // drop last digit
            }
            n = sum;
            steps++;
        }
        return steps;
    }
}
