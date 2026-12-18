package com.example.ppoa;

/** Arcade Intro: arrayReplace. */
public final class ArcadeArrayReplace {
    private ArcadeArrayReplace() {}

    /** Returns a copy of the array where every elemToReplace becomes substitutionElem. */
    public static int[] arrayReplace(int[] inputArray, int elemToReplace, int substitutionElem) {
        int[] result = new int[inputArray.length];
        for (int i = 0; i < inputArray.length; i++) {
            if (inputArray[i] == elemToReplace) {
                result[i] = substitutionElem;
            } else {
                result[i] = inputArray[i];
            }
        }
        return result;
    }
}
