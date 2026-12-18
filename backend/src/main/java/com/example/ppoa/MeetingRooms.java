package com.example.ppoa;

import java.util.Arrays;

/** PP-057: minimum number of rooms so that no two overlapping meetings share one. */
public final class MeetingRooms {
    private MeetingRooms() {}

    /**
     * Meetings are {start, end} and half-open: a meeting ending at 10 does not
     * clash with one starting at 10.
     */
    public static int minRooms(int[][] meetings) {
        int n = meetings.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = meetings[i][0];
            ends[i] = meetings[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0;
        int best = 0;
        int endIndex = 0;
        for (int i = 0; i < n; i++) {
            // Free every room whose meeting finished by the time this one starts.
            while (endIndex < n && ends[endIndex] <= starts[i]) {
                endIndex++;
                rooms--;
            }
            rooms++;
            best = Math.max(best, rooms);
        }
        return best;
    }

    /** O(n^2): at each meeting's start, count how many meetings are running. */
    public static int bruteForce(int[][] meetings) {
        int best = 0;
        for (int[] m : meetings) {
            int running = 0;
            for (int[] other : meetings) {
                if (other[0] <= m[0] && m[0] < other[1]) {
                    running++;
                }
            }
            best = Math.max(best, running);
        }
        return best;
    }
}
