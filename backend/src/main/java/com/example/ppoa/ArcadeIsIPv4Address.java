package com.example.ppoa;

/** Arcade Intro: is the string a valid IPv4 address (four numbers 0..255 separated by dots)? */
public final class ArcadeIsIPv4Address {
    private ArcadeIsIPv4Address() {}

    /** Leading zeros are accepted (as in the original task), each part has 1 to 3 digits. */
    public static boolean solve(String inputString) {
        // The -1 limit keeps empty trailing parts, so "1.1.1.1." is rejected.
        String[] parts = inputString.split("\\.", -1);
        if (parts.length != 4) {
            return false;
        }
        for (String part : parts) {
            if (part.length() < 1 || part.length() > 3) {
                return false;
            }
            int value = 0;
            for (int i = 0; i < part.length(); i++) {
                char c = part.charAt(i);
                if (c < '0' || c > '9') {
                    return false;
                }
                value = value * 10 + (c - '0');
            }
            if (value > 255) {
                return false;
            }
        }
        return true;
    }
}
