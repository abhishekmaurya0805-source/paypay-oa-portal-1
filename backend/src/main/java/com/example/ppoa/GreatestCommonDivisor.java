package com.example.ppoa;

/** PP-018: greatest common divisor of two non-negative integers. */
public final class GreatestCommonDivisor {
    private GreatestCommonDivisor() {}

    /** Euclid: gcd(a, b) = gcd(b, a % b) until b is 0. O(log min(a,b)). */
    public static long solve(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    /** Count down from the smaller number until something divides both. O(min(a,b)). */
    public static long bruteForce(long a, long b) {
        if (a == 0) {
            return b;
        }
        if (b == 0) {
            return a;
        }
        for (long d = Math.min(a, b); d >= 1; d--) {
            if (a % d == 0 && b % d == 0) {
                return d;
            }
        }
        return 1;
    }
}
