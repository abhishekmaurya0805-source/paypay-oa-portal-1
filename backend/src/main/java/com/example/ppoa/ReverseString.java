package com.example.ppoa;

/** PP-012: reverse a string. */
public final class ReverseString {
    private ReverseString() {}

    /** Two pointers swap characters from both ends moving inward. O(n) time, O(n) space for the char copy. */
    public static String solve(String s) {
        char[] chars = s.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char tmp = chars[left];
            chars[left] = chars[right];
            chars[right] = tmp;
            left++;
            right--;
        }
        return new String(chars);
    }

    /** Builds the answer by prepending each character (O(n^2) because of repeated copying). */
    public static String bruteForce(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            result = s.charAt(i) + result;
        }
        return result;
    }
}
