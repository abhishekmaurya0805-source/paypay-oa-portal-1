package com.example.ppoa;

/** Arcade Intro: areEquallyStrong. */
public final class ArcadeAreEquallyStrong {
    private ArcadeAreEquallyStrong() {}

    /** Equal strength: same strongest arm and same weakest arm (hands can be swapped). */
    public static boolean areEquallyStrong(int yourLeft, int yourRight, int friendsLeft, int friendsRight) {
        int yourMax = Math.max(yourLeft, yourRight);
        int yourMin = Math.min(yourLeft, yourRight);
        int friendMax = Math.max(friendsLeft, friendsRight);
        int friendMin = Math.min(friendsLeft, friendsRight);
        return yourMax == friendMax && yourMin == friendMin;
    }
}
