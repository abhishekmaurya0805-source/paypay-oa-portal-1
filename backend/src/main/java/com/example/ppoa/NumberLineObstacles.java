package com.example.ppoa;

import java.util.TreeSet;

/** PP-167: build obstacles on a number line and check whether a block of a given size is free. */
public final class NumberLineObstacles {
    private NumberLineObstacles() {}

    /**
     * [1, x] builds an obstacle; [2, x, size] asks whether [x - (size-1), x + (size-1)] is free ("1") or not ("0").
     * A sorted set finds the first obstacle at or after the left end in O(log n); the block is blocked if that
     * obstacle is not beyond the right end. Longs avoid overflow (x +/- size can pass 2^31). O(n log n) total.
     */
    public static String solve(int[][] operations) {
        TreeSet<Long> obstacles = new TreeSet<>();
        StringBuilder answers = new StringBuilder();
        for (int[] op : operations) {
            long x = op[1];
            if (op[0] == 1) {
                obstacles.add(x);
            } else {
                long reach = (long) op[2] - 1;
                Long first = obstacles.ceiling(x - reach); // first obstacle at or after the left end
                boolean blocked = first != null && first <= x + reach;
                answers.append(blocked ? '0' : '1');
            }
        }
        return answers.toString();
    }

    /** Checks every obstacle for every query. O(n^2). */
    public static String bruteForce(int[][] operations) {
        java.util.List<Long> obstacles = new java.util.ArrayList<>();
        StringBuilder answers = new StringBuilder();
        for (int[] op : operations) {
            if (op[0] == 1) {
                obstacles.add((long) op[1]);
            } else {
                long reach = (long) op[2] - 1;
                boolean blocked = false;
                for (long o : obstacles) {
                    if (o >= op[1] - reach && o <= op[1] + reach) {
                        blocked = true;
                    }
                }
                answers.append(blocked ? '0' : '1');
            }
        }
        return answers.toString();
    }
}
