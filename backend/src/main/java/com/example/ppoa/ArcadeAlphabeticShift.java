package com.example.ppoa;

/** Arcade Intro: alphabeticShift. */
public final class ArcadeAlphabeticShift {
    private ArcadeAlphabeticShift() {}

    /** Replaces each lowercase letter with the next one; 'z' wraps to 'a'. */
    public static String alphabeticShift(String inputString) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < inputString.length(); i++) {
            char c = inputString.charAt(i);
            if (c == 'z') {
                result.append('a');
            } else {
                result.append((char) (c + 1));
            }
        }
        return result.toString();
    }
}
