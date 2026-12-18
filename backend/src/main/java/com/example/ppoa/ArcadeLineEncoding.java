package com.example.ppoa;

/** Arcade Intro: run-length encode a string; runs of length 1 omit the count ("aabbbc" -> "2a3bc"). */
public final class ArcadeLineEncoding {
    private ArcadeLineEncoding() {}

    public static String lineEncoding(String s) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            // find the end of the current run of equal characters
            int j = i;
            while (j < s.length() && s.charAt(j) == s.charAt(i)) {
                j++;
            }
            int runLength = j - i;
            if (runLength > 1) {
                result.append(runLength);
            }
            result.append(s.charAt(i));
            i = j;
        }
        return result.toString();
    }
}
