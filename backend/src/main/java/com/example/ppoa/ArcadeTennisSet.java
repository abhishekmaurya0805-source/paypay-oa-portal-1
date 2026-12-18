package com.example.ppoa;

/** Arcade Intro: could these be the final game counts of a finished tennis set? */
public final class ArcadeTennisSet {
    private ArcadeTennisSet() {}

    public static boolean tennisSet(int score1, int score2) {
        int high = Math.max(score1, score2);
        int low = Math.min(score1, score2);
        // winner has 6 and the other at most 4
        if (high == 6 && low <= 4) {
            return true;
        }
        // winner has 7 after a 5-5 or a 6-6 situation (7-5 or 7-6)
        return high == 7 && (low == 5 || low == 6);
    }
}
