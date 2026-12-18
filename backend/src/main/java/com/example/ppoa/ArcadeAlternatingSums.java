package com.example.ppoa;

/** Arcade Intro: alternatingSums. */
public final class ArcadeAlternatingSums {
    private ArcadeAlternatingSums() {}

    /** Splits people into two teams by position; returns {team1 weight, team2 weight}. */
    public static int[] alternatingSums(int[] a) {
        int team1 = 0; // indices 0, 2, 4, ...
        int team2 = 0; // indices 1, 3, 5, ...
        for (int i = 0; i < a.length; i++) {
            if (i % 2 == 0) {
                team1 += a[i];
            } else {
                team2 += a[i];
            }
        }
        return new int[] {team1, team2};
    }
}
