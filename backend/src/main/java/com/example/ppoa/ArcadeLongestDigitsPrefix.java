package com.example.ppoa;

/** Arcade Intro: return the longest prefix made only of digits. */
public final class ArcadeLongestDigitsPrefix {
    private ArcadeLongestDigitsPrefix() {}

    public static String longestDigitsPrefix(String inputString) {
        int end = 0;
        // advance while the character is a digit
        while (end < inputString.length() && Character.isDigit(inputString.charAt(end))) {
            end++;
        }
        return inputString.substring(0, end);
    }
}
