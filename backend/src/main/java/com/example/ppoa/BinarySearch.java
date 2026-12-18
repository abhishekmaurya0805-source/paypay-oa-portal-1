package com.example.ppoa;

/** PP-021: find a target in a sorted array. */
public final class BinarySearch {
    private BinarySearch() {}

    /** Halve the search range each step. Returns index or -1. O(log n). */
    public static int solve(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2; // avoids int overflow of (low + high)
            if (sorted[mid] == target) {
                return mid;
            } else if (sorted[mid] < target) {
                low = mid + 1; // target is in the right half
            } else {
                high = mid - 1; // target is in the left half
            }
        }
        return -1;
    }

    /** Linear scan. O(n). */
    public static int bruteForce(int[] sorted, int target) {
        for (int i = 0; i < sorted.length; i++) {
            if (sorted[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
