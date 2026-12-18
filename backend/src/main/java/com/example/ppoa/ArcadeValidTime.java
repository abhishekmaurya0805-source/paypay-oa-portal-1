package com.example.ppoa;

/** Arcade Intro: is "HH:MM" a valid 24-hour time? */
public final class ArcadeValidTime {
    private ArcadeValidTime() {}

    public static boolean validTime(String time) {
        if (time.length() != 5 || time.charAt(2) != ':') {
            return false;
        }
        String hourText = time.substring(0, 2);
        String minuteText = time.substring(3, 5);
        if (!allDigits(hourText) || !allDigits(minuteText)) {
            return false;
        }
        int hour = Integer.parseInt(hourText);
        int minute = Integer.parseInt(minuteText);
        return hour <= 23 && minute <= 59;
    }

    private static boolean allDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < '0' || s.charAt(i) > '9') {
                return false;
            }
        }
        return true;
    }
}
