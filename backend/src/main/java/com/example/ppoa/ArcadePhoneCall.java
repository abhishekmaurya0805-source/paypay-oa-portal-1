package com.example.ppoa;

/** Arcade Intro: longest call you can afford; price per minute changes at minute 2 and minute 11. */
public final class ArcadePhoneCall {
    private ArcadePhoneCall() {}

    public static int phoneCall(int min1, int min2_1, int min2_10, int s) {
        int minutes = 0;
        int money = s;
        // buy minutes one at a time while we can still afford the next one
        while (true) {
            int nextMinute = minutes + 1;
            int price;
            if (nextMinute == 1) {
                price = min1;
            } else if (nextMinute <= 10) {
                price = min2_1;
            } else {
                price = min2_10;
            }
            if (money < price) {
                break;
            }
            money -= price;
            minutes++;
        }
        return minutes;
    }
}
