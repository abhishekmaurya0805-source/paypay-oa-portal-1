package com.example.ppoa;

/** Arcade Intro: addBorder. */
public final class ArcadeAddBorder {
    private ArcadeAddBorder() {}

    /** Wraps a rectangle of text in a frame made of '*'. */
    public static String[] addBorder(String[] picture) {
        int width = picture[0].length();
        String stars = "*".repeat(width + 2);

        String[] result = new String[picture.length + 2];
        // Step 1: top border
        result[0] = stars;
        // Step 2: each row gets a '*' on both sides
        for (int i = 0; i < picture.length; i++) {
            result[i + 1] = "*" + picture[i] + "*";
        }
        // Step 3: bottom border
        result[result.length - 1] = stars;
        return result;
    }
}
