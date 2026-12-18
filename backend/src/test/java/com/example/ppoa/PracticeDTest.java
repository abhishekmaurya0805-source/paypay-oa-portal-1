package com.example.ppoa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PracticeDTest {

    @Test
    void branchWithMostFilesCases() {
        assertEquals("main", BranchWithMostFiles.solve(new String[] {"switch main", "push a", "push b", "switch dev", "push a"}));
        // same file twice in one branch counts once; the same file in another branch counts there separately
        assertEquals("issue2", BranchWithMostFiles.solve(
                new String[] {"switch branch1", "push file1", "push file1", "switch issue2", "push file1", "push file2"}));
        // returning to a branch keeps its earlier files
        assertEquals("a", BranchWithMostFiles.solve(new String[] {"switch a", "push x", "switch b", "push y", "switch a", "push z"}));
        // tie: the branch created first wins
        assertEquals("a", BranchWithMostFiles.solve(new String[] {"switch a", "push x", "switch b", "push y"}));
        // an empty branch has 0 files, so a later non-empty branch beats it
        assertEquals("b", BranchWithMostFiles.solve(new String[] {"switch a", "switch b", "push f"}));
    }

    @Test
    void bouncingDiagonalsCases() {
        // n = 2: from (0,0) the first step would leave the top, so it bounces straight down
        assertArrayEquals(new int[] {1, 3}, BouncingDiagonals.solve(new int[][] {{1, 2}, {3, 4}}));
        assertEquals(1 + 4, BouncingDiagonals.weightOfDiagonal(new int[][] {{1, 2}, {3, 4}}, 0));
        assertEquals(3 + 2, BouncingDiagonals.weightOfDiagonal(new int[][] {{1, 2}, {3, 4}}, 1));
        // tie on weight: the smaller leftmost value goes first
        assertArrayEquals(new int[] {5, 5}, BouncingDiagonals.solve(new int[][] {{5, 0}, {5, 0}}));
        // 3x3: from row 0 the walk turns at the top and goes down; from row 2 it goes up to the top
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        assertEquals(1 + 5 + 9, BouncingDiagonals.weightOfDiagonal(m, 0)); // (0,0) (1,1) (2,2)
        assertEquals(4 + 2 + 6, BouncingDiagonals.weightOfDiagonal(m, 1)); // (1,0) (0,1), bounce, (1,2)
        assertEquals(7 + 5 + 3, BouncingDiagonals.weightOfDiagonal(m, 2)); // (2,0) (1,1) (0,2)
    }

    @Test
    void numberLineObstaclesCases() {
        assertEquals("101", NumberLineObstacles.solve(new int[][] {{2, 5, 2}, {1, 6}, {2, 5, 2}, {2, 5, 1}}));
        assertEquals("10", NumberLineObstacles.solve(new int[][] {{2, 0, 3}, {1, 2}, {2, 0, 3}}));
        // size 1 only checks x itself
        assertEquals("01", NumberLineObstacles.solve(new int[][] {{1, 4}, {2, 4, 1}, {2, 5, 1}}));
        // large coordinates must not overflow int
        assertEquals("1", NumberLineObstacles.solve(new int[][] {{1, -1_000_000_000}, {2, 1_000_000_000, 1_000_000_000}}));
        assertEquals("0", NumberLineObstacles.solve(new int[][] {{1, 1_000_000_000}, {2, 1_000_000_000, 1_000_000_000}}));
        assertEquals("", NumberLineObstacles.solve(new int[][] {{1, 3}}));
    }

    @Test
    void numberLineObstaclesMatchesBruteForce() {
        Random random = new Random(7);
        for (int round = 0; round < 200; round++) {
            int[][] ops = new int[30][];
            java.util.Set<Integer> built = new java.util.HashSet<>();
            for (int i = 0; i < ops.length; i++) {
                int x = random.nextInt(41) - 20;
                if (random.nextBoolean() && !built.contains(x)) {
                    built.add(x);
                    ops[i] = new int[] {1, x};
                } else {
                    ops[i] = new int[] {2, x, 1 + random.nextInt(6)};
                }
            }
            assertEquals(NumberLineObstacles.bruteForce(ops), NumberLineObstacles.solve(ops));
        }
    }
}
