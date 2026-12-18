package com.example.ppoa;

/** Arcade Intro: first digit character in a string. */
public final class ArcadeFirstDigit {
    private ArcadeFirstDigit() {}

    /** The input is guaranteed to contain at least one digit. */
    public static char solve(String inputString) {
        for (int i = 0; i < inputString.length(); i++) {
            char c = inputString.charAt(i);
            if (c >= '0' && c <= '9') {
                return c;
            }
        }
        throw new IllegalArgumentException("no digit");
    }
}
