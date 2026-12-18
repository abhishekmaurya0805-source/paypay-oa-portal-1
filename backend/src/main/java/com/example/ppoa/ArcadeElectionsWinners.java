package com.example.ppoa;

/** Arcade Intro: how many candidates still have a chance to win. */
public final class ArcadeElectionsWinners {
    private ArcadeElectionsWinners() {}

    /** k voters have not voted yet and may all vote for a single candidate. */
    public static int solve(int[] votes, int k) {
        int max = votes[0];
        for (int v : votes) {
            if (v > max) {
                max = v;
            }
        }
        if (k == 0) {
            // Nobody can change anything: there is a winner only if the top score is unique.
            int leaders = 0;
            for (int v : votes) {
                if (v == max) {
                    leaders++;
                }
            }
            return leaders == 1 ? 1 : 0;
        }
        int count = 0;
        for (int v : votes) {
            // Giving this candidate all k votes must put them strictly ahead of the current max.
            if (v + k > max) {
                count++;
            }
        }
        return count;
    }
}
