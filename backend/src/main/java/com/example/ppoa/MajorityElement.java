package com.example.ppoa;

import java.util.HashMap;
import java.util.Map;

/** PP-016: element appearing more than n/2 times (guaranteed to exist). */
public final class MajorityElement {
    private MajorityElement() {}

    /** Boyer-Moore voting: matching values add a vote, different ones cancel a vote. O(n) time, O(1) space. */
    public static int solve(int[] nums) {
        int candidate = 0;
        int votes = 0;
        for (int value : nums) {
            if (votes == 0) {
                candidate = value; // nobody leads, take this value
            }
            votes += (value == candidate) ? 1 : -1;
        }
        return candidate;
    }

    /** Count every value in a map and return the one above n/2. O(n) space. */
    public static int bruteForce(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) {
            int count = counts.merge(value, 1, Integer::sum);
            if (count > nums.length / 2) {
                return value;
            }
        }
        throw new IllegalArgumentException("no majority");
    }
}
