package com.example.ppoa;

/** Arcade Intro: a ticket number is lucky if the left half and right half have equal digit sums. */
public final class ArcadeIsLucky {
    private ArcadeIsLucky() {}

    public static boolean isLucky(int n) {
        String digits = String.valueOf(n);
        int half = digits.length() / 2;
        int leftSum = 0;
        int rightSum = 0;
        for (int i = 0; i < digits.length(); i++) {
            int d = digits.charAt(i) - '0';
            // first half goes left, second half goes right
            if (i < half) {
                leftSum += d;
            } else {
                rightSum += d;
            }
        }
        return leftSum == rightSum;
    }
}
