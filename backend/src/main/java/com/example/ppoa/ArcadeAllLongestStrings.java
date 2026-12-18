package com.example.ppoa;

import java.util.ArrayList;
import java.util.List;

/** Arcade Intro: allLongestStrings. */
public final class ArcadeAllLongestStrings {
    private ArcadeAllLongestStrings() {}

    /** Returns every string of maximal length, keeping the original order. */
    public static String[] allLongestStrings(String[] inputArray) {
        // Step 1: find the longest length
        int maxLength = 0;
        for (String s : inputArray) {
            if (s.length() > maxLength) {
                maxLength = s.length();
            }
        }
        // Step 2: collect the strings with that length
        List<String> result = new ArrayList<>();
        for (String s : inputArray) {
            if (s.length() == maxLength) {
                result.add(s);
            }
        }
        return result.toArray(new String[0]);
    }
}
