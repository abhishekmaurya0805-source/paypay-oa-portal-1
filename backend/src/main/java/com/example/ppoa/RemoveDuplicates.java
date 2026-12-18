package com.example.ppoa;

import java.util.LinkedHashSet;
import java.util.Set;

/** PP-014: remove duplicates, keeping the first occurrence and original order. */
public final class RemoveDuplicates {
    private RemoveDuplicates() {}

    /** A LinkedHashSet remembers what we saw and keeps insertion order. O(n) time. */
    public static int[] solve(int[] nums) {
        Set<Integer> seen = new LinkedHashSet<>();
        for (int value : nums) {
            seen.add(value); // adding a duplicate does nothing
        }
        int[] result = new int[seen.size()];
        int index = 0;
        for (int value : seen) {
            result[index++] = value;
        }
        return result;
    }

    /** For each element, scan the kept part of the result. O(n^2). */
    public static int[] bruteForce(int[] nums) {
        int[] kept = new int[nums.length];
        int size = 0;
        for (int value : nums) {
            boolean found = false;
            for (int i = 0; i < size; i++) {
                if (kept[i] == value) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                kept[size++] = value;
            }
        }
        return java.util.Arrays.copyOf(kept, size);
    }
}
