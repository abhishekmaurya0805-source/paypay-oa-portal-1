package com.example.ppoa;

/** Arcade Intro: bishopAndPawn. */
public final class ArcadeBishopAndPawn {
    private ArcadeBishopAndPawn() {}

    /** Squares like "a1", "h8". The bishop captures if both squares are on one diagonal. */
    public static boolean bishopAndPawn(String bishop, String pawn) {
        int columnGap = Math.abs(bishop.charAt(0) - pawn.charAt(0));
        int rowGap = Math.abs(bishop.charAt(1) - pawn.charAt(1));
        // Same distance across and up/down means diagonal (and they are different squares)
        return columnGap == rowGap && columnGap != 0;
    }
}
