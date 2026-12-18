package com.example.ppoa;

/** Arcade Intro: which month lengths can follow a month with the given number of days? */
public final class ArcadeMetroCard {
    private ArcadeMetroCard() {}

    public static int[] metroCard(int lastNumberOfDays) {
        // after a 31-day month the next one may have 28, 30 or 31 days
        if (lastNumberOfDays == 31) {
            return new int[] {28, 30, 31};
        }
        // after 28 or 30 days the next month always has 31 days
        return new int[] {31};
    }
}
