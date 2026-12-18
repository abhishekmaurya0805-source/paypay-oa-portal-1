package com.example.ppoa;

/** Arcade Intro: how many characters two strings share, counting repeats. */
public final class ArcadeCommonCharacterCount {
    private ArcadeCommonCharacterCount() {}

    /** Count letters in each string, then for every letter add the smaller of the two counts. */
    public static int solve(String s1, String s2) {
        int[] counts1 = new int[26];
        int[] counts2 = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            counts1[s1.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s2.length(); i++) {
            counts2[s2.charAt(i) - 'a']++;
        }
        int total = 0;
        for (int letter = 0; letter < 26; letter++) {
            // A letter can be paired only as many times as both strings have it.
            total += Math.min(counts1[letter], counts2[letter]);
        }
        return total;
    }
}
