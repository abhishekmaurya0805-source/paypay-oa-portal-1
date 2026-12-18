package com.example.ppoa;

/** Arcade Intro: longest word, where a word is a run of English letters; first one wins ties. */
public final class ArcadeLongestWord {
    private ArcadeLongestWord() {}

    private static boolean isLetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    public static String longestWord(String text) {
        String best = "";
        int i = 0;
        while (i < text.length()) {
            if (!isLetter(text.charAt(i))) {
                i++;
                continue;
            }
            // collect one word
            int j = i;
            while (j < text.length() && isLetter(text.charAt(j))) {
                j++;
            }
            // strictly longer, so earlier words win ties
            if (j - i > best.length()) {
                best = text.substring(i, j);
            }
            i = j;
        }
        return best;
    }
}
