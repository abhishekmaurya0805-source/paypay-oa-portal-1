package com.example.ppoa;

import java.util.HashSet;
import java.util.Set;

/** Arcade Intro: number of distinct characters in a string. */
public final class ArcadeDifferentSymbolsNaive {
    private ArcadeDifferentSymbolsNaive() {}

    /** Put every character into a set; the set size is the answer. */
    public static int solve(String s) {
        Set<Character> seen = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            seen.add(s.charAt(i));
        }
        return seen.size();
    }
}
