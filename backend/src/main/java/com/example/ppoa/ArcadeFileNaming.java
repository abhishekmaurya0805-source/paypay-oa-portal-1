package com.example.ppoa;

import java.util.HashSet;
import java.util.Set;

/** Arcade Intro: make file names unique by appending (1), (2), ... */
public final class ArcadeFileNaming {
    private ArcadeFileNaming() {}

    public static String[] solve(String[] names) {
        Set<String> used = new HashSet<>();
        String[] result = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            String candidate = names[i];
            int suffix = 0;
            // Keep trying name(1), name(2), ... until the name is free.
            while (used.contains(candidate)) {
                suffix++;
                candidate = names[i] + "(" + suffix + ")";
            }
            used.add(candidate);
            result[i] = candidate;
        }
        return result;
    }
}
