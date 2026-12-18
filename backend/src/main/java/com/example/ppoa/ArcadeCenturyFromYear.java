package com.example.ppoa;

/** Arcade Intro: centuryFromYear. */
public final class ArcadeCenturyFromYear {
    private ArcadeCenturyFromYear() {}

    /** Years 1..100 are century 1, 101..200 century 2, and so on. */
    public static int centuryFromYear(int year) {
        int century = year / 100;
        // Any leftover years start the next century
        if (year % 100 != 0) {
            century++;
        }
        return century;
    }
}
