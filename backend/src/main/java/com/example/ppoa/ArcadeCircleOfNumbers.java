package com.example.ppoa;

/** Arcade Intro: number directly opposite another on a circle of n numbers. */
public final class ArcadeCircleOfNumbers {
    private ArcadeCircleOfNumbers() {}

    /** n is even; the opposite number is half a circle (n / 2) further, wrapping around. */
    public static int solve(int n, int firstNumber) {
        int half = n / 2;
        // Walk half a circle forward; % n wraps us back to the start if we pass n - 1.
        return (firstNumber + half) % n;
    }
}
