package com.example.ppoa;

/** PP-032: count substrings of a lowercase word that match a 0/1 pattern (0 = vowel, 1 = consonant). */
public final class VowelConsonantPattern {
    private VowelConsonantPattern() {}

    /** Convert the word to a 0/1 string once, then slide the pattern across it. O(n*m). */
    public static int solve(String word, String pattern) {
        int m = pattern.length();
        if (m == 0 || m > word.length()) {
            return 0;
        }
        // 1 = consonant, 0 = vowel
        char[] kinds = new char[word.length()];
        for (int i = 0; i < word.length(); i++) {
            kinds[i] = isVowel(word.charAt(i)) ? '0' : '1';
        }
        int count = 0;
        for (int start = 0; start + m <= kinds.length; start++) {
            boolean matches = true;
            for (int k = 0; k < m; k++) {
                if (kinds[start + k] != pattern.charAt(k)) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                count++;
            }
        }
        return count;
    }

    private static boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    /** Build each substring, convert it, and compare strings. O(n*m) but allocates a lot. */
    public static int bruteForce(String word, String pattern) {
        int m = pattern.length();
        if (m == 0) {
            return 0;
        }
        int count = 0;
        for (int start = 0; start + m <= word.length(); start++) {
            StringBuilder converted = new StringBuilder();
            for (char c : word.substring(start, start + m).toCharArray()) {
                converted.append(isVowel(c) ? '0' : '1');
            }
            if (converted.toString().equals(pattern)) {
                count++;
            }
        }
        return count;
    }
}
