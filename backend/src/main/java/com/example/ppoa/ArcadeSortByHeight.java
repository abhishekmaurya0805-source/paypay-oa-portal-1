package com.example.ppoa;

import java.util.Arrays;

/** Arcade Intro: sort people by height but leave trees (-1) where they are. */
public final class ArcadeSortByHeight {
    private ArcadeSortByHeight() {}

    public static int[] sortByHeight(int[] a) {
        // 1) collect the people (not trees)
        int peopleCount = 0;
        for (int value : a) {
            if (value != -1) {
                peopleCount++;
            }
        }
        int[] people = new int[peopleCount];
        int k = 0;
        for (int value : a) {
            if (value != -1) {
                people[k++] = value;
            }
        }
        // 2) sort them
        Arrays.sort(people);
        // 3) put them back into the non-tree positions in order
        int[] result = new int[a.length];
        int next = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == -1) {
                result[i] = -1;
            } else {
                result[i] = people[next++];
            }
        }
        return result;
    }
}
