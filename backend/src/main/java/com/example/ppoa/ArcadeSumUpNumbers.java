package com.example.ppoa;

/** Arcade Intro: sum every maximal run of digits found in the text, as a number. */
public final class ArcadeSumUpNumbers {
    private ArcadeSumUpNumbers() {}

    public static int sumUpNumbers(String inputString) {
        int total = 0;
        int current = 0; // number being built from consecutive digits
        for (int i = 0; i < inputString.length(); i++) {
            char c = inputString.charAt(i);
            if (c >= '0' && c <= '9') {
                current = current * 10 + (c - '0');
            } else {
                total += current; // a number just ended (or current was 0)
                current = 0;
            }
        }
        total += current; // number ending at the end of the string
        return total;
    }
}
