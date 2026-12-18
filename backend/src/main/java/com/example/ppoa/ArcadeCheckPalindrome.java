package com.example.ppoa;

/** Arcade Intro: checkPalindrome. */
public final class ArcadeCheckPalindrome {
    private ArcadeCheckPalindrome() {}

    /** True if the string reads the same forwards and backwards. */
    public static boolean checkPalindrome(String inputString) {
        int left = 0;
        int right = inputString.length() - 1;
        while (left < right) {
            if (inputString.charAt(left) != inputString.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
