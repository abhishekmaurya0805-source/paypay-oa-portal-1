package com.example.ppoa;

import java.util.Arrays;

/** PP-013: are two strings anagrams of each other. */
public final class CheckAnagrams {
    private CheckAnagrams() {}

    /** Count characters of the first string up, characters of the second down; all counts must end at 0. */
    public static boolean solve(String a, String b) {
        if (a.length() != b.length()) {
            return false; // different lengths can never match
        }
        // 65536 slots cover every Java char value
        int[] counts = new int[65536];
        for (int i = 0; i < a.length(); i++) {
            counts[a.charAt(i)]++;
            counts[b.charAt(i)]--;
        }
        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    /** Sort both strings and compare. O(n log n). */
    public static boolean bruteForce(String a, String b) {
        char[] x = a.toCharArray();
        char[] y = b.toCharArray();
        Arrays.sort(x);
        Arrays.sort(y);
        return Arrays.equals(x, y);
    }
}
