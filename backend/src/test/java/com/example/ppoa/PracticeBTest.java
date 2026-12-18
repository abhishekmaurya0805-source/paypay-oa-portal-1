package com.example.ppoa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PracticeBTest {

    @Test
    void dijkstraShortestPaths() {
        int[][] edges = {{0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 1}, {2, 3, 5}};
        assertArrayEquals(new int[] {0, 3, 1, 4}, Dijkstra.solve(4, edges, 0));
        // node 4 unreachable, zero-weight edge, single node
        assertArrayEquals(new int[] {0, 0, -1}, Dijkstra.solve(3, new int[][] {{0, 1, 0}}, 0));
        assertArrayEquals(new int[] {0}, Dijkstra.solve(1, new int[0][], 0));
        assertThrows(IllegalArgumentException.class,
                () -> Dijkstra.solve(2, new int[][] {{0, 1, -1}}, 0));
        Random rnd = new Random(1);
        for (int t = 0; t < 100; t++) {
            int n = 1 + rnd.nextInt(7);
            int[][] e = new int[rnd.nextInt(15)][];
            for (int i = 0; i < e.length; i++) {
                e[i] = new int[] {rnd.nextInt(n), rnd.nextInt(n), rnd.nextInt(10)};
            }
            assertArrayEquals(Dijkstra.bruteForce(n, e, 0), Dijkstra.solve(n, e, 0));
        }
    }

    @Test
    void kruskalMinimumSpanningTree() {
        int[][] edges = {{0, 1, 1}, {1, 2, 2}, {0, 2, 3}, {2, 3, 4}, {1, 3, 7}};
        assertEquals(7, KruskalMst.solve(4, edges));
        assertEquals(-1, KruskalMst.solve(4, new int[][] {{0, 1, 1}, {2, 3, 1}}));
        assertEquals(0, KruskalMst.solve(1, new int[0][]));
        assertEquals(5, KruskalMst.solve(2, new int[][] {{0, 1, 9}, {0, 1, 5}, {1, 1, 0}}));
    }

    @Test
    void editDistanceBasics() {
        assertEquals(3, EditDistance.solve("kitten", "sitting"));
        assertEquals(3, EditDistance.solve("horse", "ros"));
        assertEquals(0, EditDistance.solve("", ""));
        assertEquals(4, EditDistance.solve("", "abcd"));
        assertEquals(4, EditDistance.solve("abcd", ""));
        assertEquals(0, EditDistance.solve("same", "same"));
        assertEquals(EditDistance.bruteForce("intention", "execution"),
                EditDistance.solve("intention", "execution"));
    }

    @Test
    void longestIncreasingSubsequenceLengths() {
        assertEquals(4, LongestIncreasingSubsequence.solve(new int[] {10, 9, 2, 5, 3, 7, 101, 18}));
        assertEquals(1, LongestIncreasingSubsequence.solve(new int[] {7, 7, 7}));
        assertEquals(0, LongestIncreasingSubsequence.solve(new int[0]));
        assertEquals(5, LongestIncreasingSubsequence.solve(new int[] {1, 2, 3, 4, 5}));
        assertEquals(1, LongestIncreasingSubsequence.solve(new int[] {5, 4, 3}));
        Random rnd = new Random(2);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[rnd.nextInt(15)];
            for (int i = 0; i < a.length; i++) {
                a[i] = rnd.nextInt(10) - 5;
            }
            assertEquals(LongestIncreasingSubsequence.solve(a),
                    LongestIncreasingSubsequence.solveFast(a));
        }
    }

    @Test
    void kmpPatternSearch() {
        assertEquals(2, KmpSearch.indexOf("abcabcd", "cab"));
        assertEquals(4, KmpSearch.indexOf("aaaabaaab", "ba"));
        assertEquals(-1, KmpSearch.indexOf("abc", "d"));
        assertEquals(-1, KmpSearch.indexOf("ab", "abc"));
        assertEquals(0, KmpSearch.indexOf("abc", ""));
        assertEquals(-1, KmpSearch.indexOf("", "a"));
        assertArrayEquals(new int[] {0, 1, 0, 1, 2, 3, 4, 5, 2}, KmpSearch.buildLps("aabaabaaa"));
        assertEquals(KmpSearch.bruteForce("aaaaaaab", "aaab"), KmpSearch.indexOf("aaaaaaab", "aaab"));
    }

    @Test
    void rabinKarpSubstringSearch() {
        assertEquals(2, RabinKarp.indexOf("abcabcd", "cab"));
        assertEquals(0, RabinKarp.indexOf("hello", "hello"));
        assertEquals(-1, RabinKarp.indexOf("hello", "world"));
        assertEquals(-1, RabinKarp.indexOf("hi", "hello"));
        assertEquals(0, RabinKarp.indexOf("abc", ""));
        assertEquals(4, RabinKarp.indexOf("abcdxyz", "xyz"));
        Random rnd = new Random(3);
        for (int t = 0; t < 300; t++) {
            String text = randomString(rnd, rnd.nextInt(20));
            String pat = randomString(rnd, rnd.nextInt(4));
            assertEquals(RabinKarp.bruteForce(text, pat), RabinKarp.indexOf(text, pat));
        }
    }

    private static String randomString(Random rnd, int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            sb.append((char) ('a' + rnd.nextInt(2)));
        }
        return sb.toString();
    }

    @Test
    void trieInsertSearchPrefix() {
        Trie trie = new Trie();
        assertFalse(trie.search("apple"));
        assertFalse(trie.startsWith("a"));
        trie.insert("apple");
        assertTrue(trie.search("apple"));
        assertFalse(trie.search("app"));
        assertTrue(trie.startsWith("app"));
        trie.insert("app");
        assertTrue(trie.search("app"));
        assertFalse(trie.startsWith("b"));
        assertTrue(trie.startsWith("")); // empty prefix matches anything
    }

    @Test
    void segmentTreeRangeSumAndUpdate() {
        SegmentTree tree = new SegmentTree(new int[] {1, 3, 5, 7, 9});
        assertEquals(25, tree.sumRange(0, 4));
        assertEquals(8, tree.sumRange(1, 2));
        assertEquals(5, tree.sumRange(2, 2));
        tree.update(2, 10);
        assertEquals(30, tree.sumRange(0, 4));
        assertEquals(13, tree.sumRange(1, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> tree.sumRange(0, 5));
        assertThrows(IllegalArgumentException.class, () -> tree.sumRange(3, 1));
        Random rnd = new Random(4);
        int[] ref = new int[11];
        SegmentTree t2 = new SegmentTree(ref);
        for (int step = 0; step < 300; step++) {
            int i = rnd.nextInt(ref.length);
            ref[i] = rnd.nextInt(100) - 50;
            t2.update(i, ref[i]);
            int l = rnd.nextInt(ref.length);
            int r = l + rnd.nextInt(ref.length - l);
            long expected = 0;
            for (int k = l; k <= r; k++) {
                expected += ref[k];
            }
            assertEquals(expected, t2.sumRange(l, r));
        }
    }

    @Test
    void nQueensCounts() {
        int[] expected = {1, 1, 0, 0, 2, 10, 4, 40, 92};
        for (int n = 1; n <= 8; n++) {
            assertEquals(expected[n], NQueens.count(n), "n=" + n);
        }
        assertEquals(0, NQueens.count(0));
    }

    @Test
    void sudokuSolverFillsBoard() {
        String[] puzzle = {
            "53..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1",
            "7...2...6", ".6....28.", "...419..5", "....8..79"};
        String[] solution = {
            "534678912", "672195348", "198342567", "859761423", "426853791",
            "713924856", "961537284", "287419635", "345286179"};
        char[][] board = new char[9][];
        for (int i = 0; i < 9; i++) {
            board[i] = puzzle[i].toCharArray();
        }
        assertTrue(SudokuSolver.solve(board));
        for (int i = 0; i < 9; i++) {
            assertEquals(solution[i], new String(board[i]));
        }
        char[][] stuck = new char[9][9];
        for (char[] row : stuck) {
            Arrays.fill(row, '.');
        }
        String firstRow = "12345678";
        for (int c = 0; c < 8; c++) {
            stuck[0][c] = firstRow.charAt(c);
        }
        stuck[1][8] = '9'; // cell (0,8) needs 9 but column 8 already has it
        assertFalse(SudokuSolver.solve(stuck));
    }

    @Test
    void largestRectangleInHistogram() {
        assertEquals(10, LargestRectangleHistogram.solve(new int[] {2, 1, 5, 6, 2, 3}));
        assertEquals(4, LargestRectangleHistogram.solve(new int[] {2, 4}));
        assertEquals(0, LargestRectangleHistogram.solve(new int[0]));
        assertEquals(5, LargestRectangleHistogram.solve(new int[] {5}));
        assertEquals(9, LargestRectangleHistogram.solve(new int[] {3, 3, 3}));
        assertEquals(0, LargestRectangleHistogram.solve(new int[] {0, 0}));
        Random rnd = new Random(5);
        for (int t = 0; t < 200; t++) {
            int[] h = new int[rnd.nextInt(12)];
            for (int i = 0; i < h.length; i++) {
                h[i] = rnd.nextInt(8);
            }
            assertEquals(LargestRectangleHistogram.bruteForce(h), LargestRectangleHistogram.solve(h));
        }
    }

    @Test
    void wordLadderShortestLength() {
        assertEquals(5, WordLadder.ladderLength("hit", "cog",
                List.of("hot", "dot", "dog", "lot", "log", "cog")));
        assertEquals(0, WordLadder.ladderLength("hit", "cog",
                List.of("hot", "dot", "dog", "lot", "log")));
        assertEquals(2, WordLadder.ladderLength("a", "c", List.of("c")));
        assertEquals(1, WordLadder.ladderLength("same", "same", List.of("same")));
        assertEquals(0, WordLadder.ladderLength("hit", "cog", List.of()));
    }

    @Test
    void trappingRainWaterTotals() {
        assertEquals(6, TrappingRainWater.solve(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
        assertEquals(9, TrappingRainWater.solve(new int[] {4, 2, 0, 3, 2, 5}));
        assertEquals(0, TrappingRainWater.solve(new int[0]));
        assertEquals(0, TrappingRainWater.solve(new int[] {3}));
        assertEquals(0, TrappingRainWater.solve(new int[] {1, 2, 3}));
        Random rnd = new Random(6);
        for (int t = 0; t < 200; t++) {
            int[] h = new int[rnd.nextInt(12)];
            for (int i = 0; i < h.length; i++) {
                h[i] = rnd.nextInt(6);
            }
            assertEquals(TrappingRainWater.bruteForce(h), TrappingRainWater.solve(h));
        }
    }

    @Test
    void arraySumHandlesEmptyAndLarge() {
        assertEquals(10, ArraySum.solve(new int[] {1, 2, 3, 4}));
        assertEquals(0, ArraySum.solve(new int[0]));
        assertEquals(0, ArraySum.solve(null));
        assertEquals(-3, ArraySum.solve(new int[] {-1, -2}));
        assertEquals(2L * Integer.MAX_VALUE, ArraySum.solve(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}));
    }

    @Test
    void extractAndReverseEvenNumbers() {
        assertEquals("21,42,6", ExtractReverseEven.solve(new int[] {120, 3, 24, 7, 6}));
        assertEquals("", ExtractReverseEven.solve(new int[] {1, 3, 5}));
        assertEquals("", ExtractReverseEven.solve(new int[0]));
        assertEquals("", ExtractReverseEven.solve(null));
        assertEquals("-21,0", ExtractReverseEven.solve(new int[] {-120, 0}));
        assertEquals("1", ExtractReverseEven.solve(new int[] {1000}));
        assertEquals("-8463847412", ExtractReverseEven.solve(new int[] {Integer.MIN_VALUE}));
    }

    @Test
    void digitFrequencyByPosition() {
        int[][] result = CharFrequencyByDigit.solve(List.of("123", "143", "923"));
        assertEquals(3, result.length);
        assertEquals(2, result[0][1]);
        assertEquals(1, result[0][9]);
        assertEquals(1, result[1][4]);
        assertEquals(2, result[1][2]);
        assertEquals(3, result[2][3]);
        assertEquals(0, CharFrequencyByDigit.solve(List.of()).length);
        assertThrows(IllegalArgumentException.class, () -> CharFrequencyByDigit.solve(List.of("12", "1")));
        assertThrows(IllegalArgumentException.class, () -> CharFrequencyByDigit.solve(List.of("1a")));
    }

    @Test
    void mergeIntervalsKeepsHighestPriority() {
        int[][] in = {{5, 8, 1}, {1, 3, 2}, {2, 4, 5}, {9, 10, 7}};
        int[][] out = MergeIntervalsWithPriority.solve(in);
        assertArrayEquals(new int[][] {{1, 4, 5}, {5, 8, 1}, {9, 10, 7}}, out);
        // touching intervals merge
        assertArrayEquals(new int[][] {{1, 5, 3}},
                MergeIntervalsWithPriority.solve(new int[][] {{1, 3, 3}, {3, 5, 1}}));
        // contained interval
        assertArrayEquals(new int[][] {{1, 10, 9}},
                MergeIntervalsWithPriority.solve(new int[][] {{1, 10, 1}, {2, 3, 9}}));
        assertEquals(0, MergeIntervalsWithPriority.solve(new int[0][]).length);
        assertEquals(5, in[0][0]); // input not modified
        assertThrows(IllegalArgumentException.class,
                () -> MergeIntervalsWithPriority.solve(new int[][] {{4, 2, 1}}));
    }

    @Test
    void robotMovementEndsAndOrigin() {
        assertArrayEquals(new int[] {1, 1}, RobotMovement.finalPosition("UR"));
        assertArrayEquals(new int[] {0, 0}, RobotMovement.finalPosition(""));
        assertArrayEquals(new int[] {-2, -1}, RobotMovement.finalPosition("LLD"));
        assertTrue(RobotMovement.returnsToOrigin("UDLR"));
        assertFalse(RobotMovement.returnsToOrigin("UUDL"));
        assertThrows(IllegalArgumentException.class, () -> RobotMovement.finalPosition("UX"));
    }

    @Test
    void stringCompressionRuns() {
        assertEquals("a3b2", StringCompression.compress("aaabb"));
        assertEquals("a1b1c1", StringCompression.compress("abc"));
        assertEquals("", StringCompression.compress(""));
        assertEquals("z1", StringCompression.compress("z"));
        assertEquals("a2b1a2", StringCompression.compress("aabaa"));
        assertEquals("a12", StringCompression.compress("aaaaaaaaaaaa"));
    }

    @Test
    void groupAnagramsByLetters() {
        List<List<String>> groups = GroupAnagrams.solve(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"});
        assertEquals(List.of(List.of("eat", "tea", "ate"), List.of("tan", "nat"), List.of("bat")), groups);
        assertEquals(List.of(List.of("")), GroupAnagrams.solve(new String[] {""}));
        assertEquals(List.of(), GroupAnagrams.solve(new String[0]));
        assertEquals(List.of(List.of("a", "a")), GroupAnagrams.solve(new String[] {"a", "a"}));
    }

    @Test
    void firstUniqueCharacterIndex() {
        assertEquals(0, FirstUniqueCharacter.solve("leetcode"));
        assertEquals(2, FirstUniqueCharacter.solve("loveleetcode"));
        assertEquals(-1, FirstUniqueCharacter.solve("aabb"));
        assertEquals(-1, FirstUniqueCharacter.solve(""));
        assertEquals(0, FirstUniqueCharacter.solve("z"));
        assertEquals(2, FirstUniqueCharacter.solve("aabcc"));
    }

    @Test
    void isomorphicStringsMapping() {
        assertTrue(IsomorphicStrings.solve("egg", "add"));
        assertFalse(IsomorphicStrings.solve("foo", "bar"));
        assertFalse(IsomorphicStrings.solve("badc", "baba")); // two letters to one target
        assertTrue(IsomorphicStrings.solve("paper", "title"));
        assertTrue(IsomorphicStrings.solve("", ""));
        assertFalse(IsomorphicStrings.solve("ab", "a"));
    }

    @Test
    void meetingRoomsMinimum() {
        assertEquals(2, MeetingRooms.minRooms(new int[][] {{0, 30}, {5, 10}, {15, 20}}));
        assertEquals(1, MeetingRooms.minRooms(new int[][] {{7, 10}, {2, 4}}));
        assertEquals(1, MeetingRooms.minRooms(new int[][] {{1, 5}, {5, 8}})); // touching is fine
        assertEquals(0, MeetingRooms.minRooms(new int[0][]));
        assertEquals(3, MeetingRooms.minRooms(new int[][] {{1, 10}, {2, 9}, {3, 8}}));
        Random rnd = new Random(7);
        for (int t = 0; t < 200; t++) {
            int[][] m = new int[rnd.nextInt(10)][];
            for (int i = 0; i < m.length; i++) {
                int s = rnd.nextInt(20);
                m[i] = new int[] {s, s + 1 + rnd.nextInt(10)};
            }
            assertEquals(MeetingRooms.bruteForce(m), MeetingRooms.minRooms(m));
        }
    }
}
