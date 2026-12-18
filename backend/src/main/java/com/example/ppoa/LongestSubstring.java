package com.example.ppoa;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** PP-002: length of the longest substring without repeated characters. */
public final class LongestSubstring {
    private LongestSubstring() {}

    /** Sliding window: O(n) time, O(min(n, alphabet)) space. */
    public static int solve(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int best = 0;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            Integer prev = lastSeen.put(s.charAt(right), right);
            if (prev != null && prev >= left) {
                left = prev + 1;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    /** O(n^2) reference: extend from every start until a repeat. */
    public static int bruteForce(String s) {
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            Set<Character> seen = new HashSet<>();
            for (int j = i; j < s.length() && seen.add(s.charAt(j)); j++) {
                best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }
}
