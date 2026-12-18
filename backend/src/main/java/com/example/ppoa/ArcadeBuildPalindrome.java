package com.example.ppoa;

/** Arcade Intro: buildPalindrome. */
public final class ArcadeBuildPalindrome {
    private ArcadeBuildPalindrome() {}

    /** Shortest palindrome that starts with st (characters are appended to the end). */
    public static String buildPalindrome(String st) {
        // Find the earliest start whose suffix is already a palindrome
        for (int start = 0; start < st.length(); start++) {
            String suffix = st.substring(start);
            if (isPalindrome(suffix)) {
                // Mirror the skipped prefix and append it
                String prefix = st.substring(0, start);
                String mirrored = new StringBuilder(prefix).reverse().toString();
                return st + mirrored;
            }
        }
        return st; // only reached for the empty string
    }

    private static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
