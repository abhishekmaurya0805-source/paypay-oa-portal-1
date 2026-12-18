package com.example.ppoa;

/** Arcade Intro: how many extra numbers are needed so the array covers every value min..max. */
public final class ArcadeMakeArrayConsecutive2 {
    private ArcadeMakeArrayConsecutive2() {}

    public static int makeArrayConsecutive2(int[] statues) {
        int min = statues[0];
        int max = statues[0];
        for (int value : statues) {
            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }
        }
        // numbers needed in total, minus the ones we already have (values are distinct)
        int needed = max - min + 1;
        return needed - statues.length;
    }
}
