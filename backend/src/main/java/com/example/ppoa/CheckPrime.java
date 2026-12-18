package com.example.ppoa;

/** PP-017: is n a prime number. */
public final class CheckPrime {
    private CheckPrime() {}

    /** Only test divisors up to sqrt(n): a bigger factor would pair with a smaller one. O(sqrt n). */
    public static boolean solve(long n) {
        if (n < 2) {
            return false;
        }
        for (long d = 2; d * d <= n; d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }

    /** Try every number below n. O(n). */
    public static boolean bruteForce(long n) {
        if (n < 2) {
            return false;
        }
        for (long d = 2; d < n; d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }
}
