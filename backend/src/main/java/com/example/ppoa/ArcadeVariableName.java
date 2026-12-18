package com.example.ppoa;

/** Arcade Intro: valid variable name = letters, digits, underscores, not starting with a digit. */
public final class ArcadeVariableName {
    private ArcadeVariableName() {}

    public static boolean variableName(String name) {
        if (name.isEmpty()) {
            return false;
        }
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            boolean isLetter = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
            boolean isDigit = c >= '0' && c <= '9';
            if (i == 0 && isDigit) {
                return false; // cannot start with a digit
            }
            if (!isLetter && !isDigit && c != '_') {
                return false;
            }
        }
        return true;
    }
}
