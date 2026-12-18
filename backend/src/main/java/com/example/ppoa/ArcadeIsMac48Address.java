package com.example.ppoa;

/** Arcade Intro: check the text looks like a MAC-48 address, e.g. 00-1B-63-84-45-E6. */
public final class ArcadeIsMac48Address {
    private ArcadeIsMac48Address() {}

    public static boolean isMAC48Address(String s) {
        // 6 groups of 2 chars plus 5 dashes = 17 characters
        if (s.length() != 17) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            // every third character (index 2, 5, 8, ...) must be a dash
            if (i % 3 == 2) {
                if (c != '-') {
                    return false;
                }
            } else {
                boolean isDigit = c >= '0' && c <= '9';
                boolean isUpperHex = c >= 'A' && c <= 'F';
                if (!isDigit && !isUpperHex) {
                    return false;
                }
            }
        }
        return true;
    }
}
