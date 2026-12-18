package com.example.ppoa;

/** Arcade Intro: is the character a decimal digit? */
public final class ArcadeIsDigit {
    private ArcadeIsDigit() {}

    public static boolean solve(char symbol) {
        return symbol >= '0' && symbol <= '9';
    }
}
