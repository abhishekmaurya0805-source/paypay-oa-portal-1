package com.example.ppoa;

/** PP-023: Fibonacci numbers, F(0)=0, F(1)=1. */
public final class FibonacciSeries {
    private FibonacciSeries() {}

    /** Iterative: keep only the last two values. O(n) time, O(1) space. Valid for n <= 92 in a long. */
    public static long solve(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        long previous = 0;
        long current = 1;
        for (int i = 0; i < n; i++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return previous; // after n steps, previous holds F(n)
    }

    /** The first count numbers of the series: F(0) .. F(count-1). */
    public static long[] series(int count) {
        long[] result = new long[count];
        for (int i = 0; i < count; i++) {
            result[i] = solve(i);
        }
        return result;
    }

    /** Plain recursion: recomputes the same values again and again. O(2^n). */
    public static long bruteForce(int n) {
        if (n < 2) {
            return n;
        }
        return bruteForce(n - 1) + bruteForce(n - 2);
    }
}
