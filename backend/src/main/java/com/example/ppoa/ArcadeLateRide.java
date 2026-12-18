package com.example.ppoa;

/** Arcade Intro: sum of the digits shown on a 24h clock n minutes after midnight (0 <= n < 1440). */
public final class ArcadeLateRide {
    private ArcadeLateRide() {}

    public static int lateRide(int n) {
        int hours = n / 60;
        int minutes = n % 60;
        // each of the four displayed digits: HH and MM
        return hours / 10 + hours % 10 + minutes / 10 + minutes % 10;
    }
}
