package com.example.ppoa;

import java.util.ArrayList;
import java.util.List;

/**
 * PP-049: keep the even numbers, reverse the digits of each, join with commas.
 *
 * <p>Spec: order of the input is kept. 0 and negative even numbers count as even.
 * The sign stays in front: -120 becomes -21. Trailing zeros vanish: 120 becomes 21.
 * A null array, or one with no even numbers, gives the empty string.
 */
public final class ExtractReverseEven {
    private ExtractReverseEven() {}

    public static String solve(int[] nums) {
        if (nums == null) {
            return "";
        }
        List<String> parts = new ArrayList<>();
        for (int n : nums) {
            if (n % 2 == 0) { // works for negatives too: -4 % 2 == 0
                parts.add(String.valueOf(reverseDigits(n)));
            }
        }
        return String.join(",", parts);
    }

    private static long reverseDigits(int n) {
        long value = Math.abs((long) n); // long avoids trouble with Integer.MIN_VALUE
        long reversed = 0;
        while (value > 0) {
            reversed = reversed * 10 + value % 10; // take the last digit, append it
            value /= 10;
        }
        return n < 0 ? -reversed : reversed;
    }
}
