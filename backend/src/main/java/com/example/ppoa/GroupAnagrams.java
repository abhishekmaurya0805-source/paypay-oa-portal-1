package com.example.ppoa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** PP-054: group words that are anagrams of each other. */
public final class GroupAnagrams {
    private GroupAnagrams() {}

    /** Groups appear in order of first occurrence; words keep their input order. */
    public static List<List<String>> solve(String[] words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            // Anagrams become identical once their letters are sorted.
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }
}
