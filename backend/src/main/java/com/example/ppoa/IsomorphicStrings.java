package com.example.ppoa;

import java.util.HashMap;
import java.util.Map;

/** PP-056: can the letters of s be consistently renamed to get t? */
public final class IsomorphicStrings {
    private IsomorphicStrings() {}

    public static boolean solve(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Character> sToT = new HashMap<>();
        Map<Character, Character> tToS = new HashMap<>(); // needed so two letters cannot share a target
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            if (sToT.containsKey(a) && sToT.get(a) != b) {
                return false;
            }
            if (tToS.containsKey(b) && tToS.get(b) != a) {
                return false;
            }
            sToT.put(a, b);
            tToS.put(b, a);
        }
        return true;
    }
}
