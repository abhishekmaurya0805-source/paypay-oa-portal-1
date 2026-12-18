package com.example.ppoa;

import java.util.ArrayList;
import java.util.List;

/** Arcade Intro: areSimilar. */
public final class ArcadeAreSimilar {
    private ArcadeAreSimilar() {}

    /** True if a can become b by swapping at most one pair of elements in a. */
    public static boolean areSimilar(int[] a, int[] b) {
        // Step 1: record the positions where the arrays differ
        List<Integer> diff = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                diff.add(i);
            }
        }
        // Step 2: no differences means already equal
        if (diff.isEmpty()) {
            return true;
        }
        // Step 3: exactly two differences that cross-match means one swap fixes it
        if (diff.size() == 2) {
            int i = diff.get(0);
            int j = diff.get(1);
            return a[i] == b[j] && a[j] == b[i];
        }
        return false;
    }
}
