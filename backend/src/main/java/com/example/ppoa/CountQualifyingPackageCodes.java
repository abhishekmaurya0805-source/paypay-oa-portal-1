package com.example.ppoa;

/** PP-058: count codes divisible by 3 whose digits contain at least two 7s. */
public final class CountQualifyingPackageCodes {
    private CountQualifyingPackageCodes() {}

    /** One pass over the array; each code is checked with two simple rules. O(n * digits). */
    public static int solve(int[] packageCodes) {
        int count = 0;
        for (int code : packageCodes) {
            // Rule 1: divisible by 3 (also true for 0 and negative multiples of 3).
            boolean divisibleByThree = code % 3 == 0;
            // Rule 2: at least two '7' digits. Use long so Math.abs(Integer.MIN_VALUE) is safe.
            boolean twoSevens = countSevens(Math.abs((long) code)) >= 2;
            if (divisibleByThree && twoSevens) {
                count++;
            }
        }
        return count;
    }

    private static int countSevens(long value) {
        int sevens = 0;
        for (char c : Long.toString(value).toCharArray()) {
            if (c == '7') {
                sevens++;
            }
        }
        return sevens;
    }
}
