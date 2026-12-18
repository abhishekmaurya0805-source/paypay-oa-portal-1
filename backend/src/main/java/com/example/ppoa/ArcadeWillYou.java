package com.example.ppoa;

/** Arcade Intro: will you? Yes if exactly one of "young and beautiful" and "loved" is true. */
public final class ArcadeWillYou {
    private ArcadeWillYou() {}

    public static boolean willYou(boolean young, boolean beautiful, boolean loved) {
        boolean youngAndBeautiful = young && beautiful;
        // exactly one of the two conditions holds
        return youngAndBeautiful != loved;
    }
}
