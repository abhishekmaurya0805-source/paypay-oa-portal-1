package com.example.ppoa;

/** Arcade Intro: decode a string of 8-bit binary groups into text. */
public final class ArcadeMessageFromBinaryCode {
    private ArcadeMessageFromBinaryCode() {}

    public static String messageFromBinaryCode(String code) {
        StringBuilder message = new StringBuilder();
        // take 8 bits at a time
        for (int start = 0; start + 8 <= code.length(); start += 8) {
            String group = code.substring(start, start + 8);
            int value = Integer.parseInt(group, 2);
            message.append((char) value);
        }
        return message.toString();
    }
}
