package com.example.ppoa;

/** Arcade Intro: each letter b..z must appear no more often than the letter before it. */
public final class ArcadeIsBeautifulString {
    private ArcadeIsBeautifulString() {}

    public static boolean solve(String inputString) {
        int[] counts = new int[26];
        for (int i = 0; i < inputString.length(); i++) {
            counts[inputString.charAt(i) - 'a']++;
        }
        // Compare each letter with the one just before it in the alphabet.
        for (int letter = 1; letter < 26; letter++) {
            if (counts[letter] > counts[letter - 1]) {
                return false;
            }
        }
        return true;
    }
}
