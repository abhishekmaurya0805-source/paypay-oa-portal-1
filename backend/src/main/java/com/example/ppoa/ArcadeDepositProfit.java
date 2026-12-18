package com.example.ppoa;

/** Arcade Intro: years until a deposit grows to a threshold. */
public final class ArcadeDepositProfit {
    private ArcadeDepositProfit() {}

    /** rate is a yearly percent, added to the balance at the end of each year. */
    public static int solve(int deposit, int rate, int threshold) {
        double balance = deposit;
        int years = 0;
        // Keep adding yearly interest until we reach the goal.
        while (balance < threshold) {
            balance = balance + balance * rate / 100.0;
            years++;
        }
        return years;
    }
}
