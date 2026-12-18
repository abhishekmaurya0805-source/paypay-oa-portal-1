package com.example.ppoa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.ppoa.LevelOrder.TreeNode;
import com.example.ppoa.RateLimiter.Config;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;

class SolutionsTest {

    @Test
    void twoSumBasicsAndOverflow() {
        assertArrayEquals(new int[] {0, 1}, TwoSum.solve(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {0, 1}, TwoSum.solve(new int[] {3, 3}, 6));
        assertArrayEquals(new int[] {0, 1},
                TwoSum.solve(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE}, -1));
        assertThrows(IllegalArgumentException.class, () -> TwoSum.solve(new int[] {1, 2}, 10));
    }

    @Test
    void twoSumMatchesBruteForceOnRandomInput() {
        Random rnd = new Random(1);
        for (int t = 0; t < 200; t++) {
            int[] a = rnd.ints(8, -20, 20).toArray();
            int target = a[0] + a[a.length - 1];
            int[] fast = TwoSum.solve(a, target);
            assertEquals(target, a[fast[0]] + a[fast[1]]);
            assertTrue(fast[0] != fast[1]);
            assertEquals(target, a[TwoSum.bruteForce(a, target)[0]] + a[TwoSum.bruteForce(a, target)[1]]);
        }
    }

    @Test
    void longestSubstring() {
        assertEquals(3, LongestSubstring.solve("abcabcbb"));
        assertEquals(1, LongestSubstring.solve("bbbb"));
        assertEquals(3, LongestSubstring.solve("pwwkew"));
        assertEquals(2, LongestSubstring.solve("abba"));
        assertEquals(0, LongestSubstring.solve(""));
        Random rnd = new Random(2);
        for (int t = 0; t < 200; t++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 20; i++) {
                sb.append((char) ('a' + rnd.nextInt(4)));
            }
            assertEquals(LongestSubstring.bruteForce(sb.toString()), LongestSubstring.solve(sb.toString()));
        }
    }

    @Test
    void mergeIntervals() {
        assertArrayEquals(new int[][] {{1, 6}, {8, 10}, {15, 18}},
                MergeIntervals.solve(new int[][] {{8, 10}, {1, 3}, {2, 6}, {15, 18}}));
        assertArrayEquals(new int[][] {{1, 5}}, MergeIntervals.solve(new int[][] {{1, 4}, {4, 5}}));
        assertArrayEquals(new int[][] {{1, 10}}, MergeIntervals.solve(new int[][] {{1, 10}, {2, 3}}));
        assertEquals(0, MergeIntervals.solve(new int[0][]).length);
    }

    @Test
    void numberOfIslands() {
        char[][] grid = {
            "11000".toCharArray(), "11000".toCharArray(), "00100".toCharArray(), "00011".toCharArray()};
        assertEquals(3, NumberOfIslands.solve(grid));
        assertEquals(0, NumberOfIslands.solve(new char[0][]));
        assertEquals(0, NumberOfIslands.solve(new char[][] {"000".toCharArray()}));
        assertEquals(1, NumberOfIslands.solve(new char[][] {"1".toCharArray()}));
    }

    @Test
    void lruCacheEvictsLeastRecentlyUsed() {
        LruCache<Integer, String> cache = new LruCache<>(2);
        cache.put(1, "a");
        cache.put(2, "b");
        assertEquals(Optional.of("a"), cache.get(1)); // 2 is now eldest
        cache.put(3, "c");
        assertEquals(Optional.empty(), cache.get(2));
        assertEquals(Optional.of("c"), cache.get(3));
        cache.put(1, "z"); // update, not insert
        assertEquals(2, cache.size());
        assertThrows(IllegalArgumentException.class, () -> new LruCache<Integer, Integer>(0));
    }

    @Test
    void coinChange() {
        assertEquals(3, CoinChange.solve(new int[] {1, 2, 5}, 11));
        assertEquals(-1, CoinChange.solve(new int[] {2}, 3));
        assertEquals(0, CoinChange.solve(new int[] {1}, 0));
        Random rnd = new Random(3);
        for (int t = 0; t < 100; t++) {
            int[] coins = {2 + rnd.nextInt(3), 3 + rnd.nextInt(4), 5 + rnd.nextInt(5)};
            int amount = rnd.nextInt(25);
            assertEquals(CoinChange.bruteForce(coins, amount), CoinChange.solve(coins, amount));
        }
    }

    @Test
    void topKFrequent() {
        int[] result = TopKFrequent.solve(new int[] {1, 1, 1, 2, 2, 3}, 2);
        assertArrayEquals(new int[] {1, 2}, result);
        assertArrayEquals(new int[] {1}, TopKFrequent.solve(new int[] {1}, 1));
        assertEquals(3, TopKFrequent.solve(new int[] {4, 5, 6}, 5).length);
    }

    @Test
    void rateLimiterSlidingWindow() {
        AtomicLong now = new AtomicLong(0);
        RateLimiter limiter = new RateLimiter(new Config(2, 1000), now::get);
        assertTrue(limiter.allow("u"));
        assertTrue(limiter.allow("u"));
        assertFalse(limiter.allow("u"));
        assertTrue(limiter.allow("other"));
        now.set(1000); // first two requests have aged out exactly at the window edge
        assertTrue(limiter.allow("u"));
        assertThrows(IllegalArgumentException.class, () -> new Config(0, 10));
    }

    @Test
    void levelOrder() {
        TreeNode root = new TreeNode(3, TreeNode.leaf(9),
                new TreeNode(20, TreeNode.leaf(15), TreeNode.leaf(7)));
        assertEquals(List.of(List.of(3), List.of(9, 20), List.of(15, 7)), LevelOrder.solve(root));
        assertEquals(List.of(), LevelOrder.solve(null));
    }

    @Test
    void subsets() {
        List<List<Integer>> all = Subsets.solve(new int[] {1, 2, 3});
        assertEquals(8, all.size());
        Set<List<Integer>> unique = new HashSet<>(all);
        assertEquals(8, unique.size());
        assertTrue(unique.contains(List.of()));
        assertTrue(unique.contains(List.of(1, 3)));
        assertEquals(List.of(List.of()), Subsets.solve(new int[0]));
    }

    @Test
    void singleNumber() {
        assertEquals(4, SingleNumber.solve(new int[] {4, 1, 2, 1, 2}));
        assertEquals(1, SingleNumber.solve(new int[] {1}));
        int[] a = {7, -3, 7, 9, 9};
        assertEquals(SingleNumber.bruteForce(a), SingleNumber.solve(a));
        assertEquals(-3, SingleNumber.solve(Arrays.copyOf(a, 5)));
    }
}
