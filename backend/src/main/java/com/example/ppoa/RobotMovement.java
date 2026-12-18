package com.example.ppoa;

/** PP-052: follow U/D/L/R commands from (0,0). U = y+1, D = y-1, L = x-1, R = x+1. */
public final class RobotMovement {
    private RobotMovement() {}

    /** Returns {x, y} after all commands. Any other character throws. */
    public static int[] finalPosition(String commands) {
        int x = 0;
        int y = 0;
        for (char c : commands.toCharArray()) {
            switch (c) {
                case 'U' -> y++;
                case 'D' -> y--;
                case 'L' -> x--;
                case 'R' -> x++;
                default -> throw new IllegalArgumentException("bad command: " + c);
            }
        }
        return new int[] {x, y};
    }

    /** True if the robot ends where it started. */
    public static boolean returnsToOrigin(String commands) {
        int[] p = finalPosition(commands);
        return p[0] == 0 && p[1] == 0;
    }
}
