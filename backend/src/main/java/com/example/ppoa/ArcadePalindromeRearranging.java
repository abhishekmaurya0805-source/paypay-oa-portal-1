package com.example.ppoa;

/** Arcade Intro: can the letters be rearranged into a palindrome? */
public final class ArcadePalindromeRearranging {
    private ArcadePalindromeRearranging() {}

    public static boolean palindromeRearranging(String inputString) {
        int[] counts = new int[26];
        for (int i = 0; i < inputString.length(); i++) {
            counts[inputString.charAt(i) - 'a']++;
        }
        // a palindrome allows at most one letter with an odd count (the middle one)
        int oddLetters = 0;
        for (int count : counts) {
            if (count % 2 == 1) {
                oddLetters++;
            }
        }
        return oddLetters <= 1;
    }
}
