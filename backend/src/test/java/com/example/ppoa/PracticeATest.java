package com.example.ppoa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PracticeATest {

    @Test
    void reverseStringCases() {
        assertEquals("olleh", ReverseString.solve("hello"));
        assertEquals("", ReverseString.solve(""));
        assertEquals("a", ReverseString.solve("a"));
        assertEquals("cba", ReverseString.bruteForce("abc"));
    }

    @Test
    void checkAnagramsCases() {
        assertTrue(CheckAnagrams.solve("listen", "silent"));
        assertFalse(CheckAnagrams.solve("abc", "abd"));
        assertFalse(CheckAnagrams.solve("aab", "ab"));
        assertTrue(CheckAnagrams.solve("", ""));
        assertFalse(CheckAnagrams.solve("aab", "abb"));
        assertTrue(CheckAnagrams.bruteForce("rat", "tar"));
    }

    @Test
    void removeDuplicatesKeepsFirstOrder() {
        assertArrayEquals(new int[] {3, 1, 2}, RemoveDuplicates.solve(new int[] {3, 1, 3, 2, 1, 2}));
        assertArrayEquals(new int[] {}, RemoveDuplicates.solve(new int[] {}));
        assertArrayEquals(new int[] {5}, RemoveDuplicates.solve(new int[] {5, 5, 5}));
        assertArrayEquals(new int[] {3, 1, 2}, RemoveDuplicates.bruteForce(new int[] {3, 1, 3, 2, 1, 2}));
    }

    @Test
    void missingNumberCases() {
        assertEquals(2, MissingNumber.solve(new int[] {3, 0, 1}));
        assertEquals(0, MissingNumber.solve(new int[] {1}));
        assertEquals(1, MissingNumber.solve(new int[] {0}));
        assertEquals(8, MissingNumber.solve(new int[] {9, 6, 4, 2, 3, 5, 7, 0, 1}));
        assertEquals(2, MissingNumber.bruteForce(new int[] {3, 0, 1}));
    }

    @Test
    void majorityElementCases() {
        assertEquals(3, MajorityElement.solve(new int[] {3, 2, 3}));
        assertEquals(2, MajorityElement.solve(new int[] {2, 2, 1, 1, 1, 2, 2}));
        assertEquals(7, MajorityElement.solve(new int[] {7}));
        assertEquals(-1, MajorityElement.solve(new int[] {-1, -1, 4}));
        assertEquals(2, MajorityElement.bruteForce(new int[] {2, 2, 1, 1, 1, 2, 2}));
    }

    @Test
    void checkPrimeCases() {
        assertFalse(CheckPrime.solve(-7));
        assertFalse(CheckPrime.solve(0));
        assertFalse(CheckPrime.solve(1));
        assertTrue(CheckPrime.solve(2));
        assertTrue(CheckPrime.solve(97));
        assertFalse(CheckPrime.solve(91));
        assertTrue(CheckPrime.solve(1_000_000_007L));
        for (int n = -2; n < 200; n++) {
            assertEquals(CheckPrime.bruteForce(n), CheckPrime.solve(n), "n=" + n);
        }
    }

    @Test
    void greatestCommonDivisorCases() {
        assertEquals(6, GreatestCommonDivisor.solve(48, 18));
        assertEquals(5, GreatestCommonDivisor.solve(5, 0));
        assertEquals(5, GreatestCommonDivisor.solve(0, 5));
        assertEquals(1, GreatestCommonDivisor.solve(17, 13));
        assertEquals(7, GreatestCommonDivisor.solve(7, 7));
        for (int a = 0; a < 40; a++) {
            for (int b = 0; b < 40; b++) {
                assertEquals(GreatestCommonDivisor.bruteForce(a, b), GreatestCommonDivisor.solve(a, b));
            }
        }
    }

    @Test
    void validParenthesesCases() {
        assertTrue(ValidParentheses.solve("()[]{}"));
        assertTrue(ValidParentheses.solve("{[()]}"));
        assertTrue(ValidParentheses.solve(""));
        assertFalse(ValidParentheses.solve("(]"));
        assertFalse(ValidParentheses.solve("(("));
        assertFalse(ValidParentheses.solve(")"));
        assertFalse(ValidParentheses.solve("([)]"));
        assertEquals(ValidParentheses.bruteForce("{[()]}"), ValidParentheses.solve("{[()]}"));
        assertEquals(ValidParentheses.bruteForce("([)]"), ValidParentheses.solve("([)]"));
    }

    @Test
    void queueUsingStacksKeepsFifoOrder() {
        QueueUsingStacks.MyQueue queue = new QueueUsingStacks.MyQueue();
        assertTrue(queue.isEmpty());
        assertThrows(NoSuchElementException.class, queue::pop);
        queue.push(1);
        queue.push(2);
        assertEquals(1, queue.peek());
        queue.push(3);
        assertEquals(1, queue.pop());
        queue.push(4);
        assertEquals(2, queue.pop());
        assertEquals(3, queue.pop());
        assertEquals(4, queue.pop());
        assertTrue(queue.isEmpty());
    }

    @Test
    void binarySearchCases() {
        int[] nums = {-5, -1, 0, 3, 8, 12};
        assertEquals(0, BinarySearch.solve(nums, -5));
        assertEquals(5, BinarySearch.solve(nums, 12));
        assertEquals(3, BinarySearch.solve(nums, 3));
        assertEquals(-1, BinarySearch.solve(nums, 4));
        assertEquals(-1, BinarySearch.solve(new int[] {}, 1));
        assertEquals(0, BinarySearch.solve(new int[] {9}, 9));
        assertEquals(3, BinarySearch.bruteForce(nums, 3));
    }

    @Test
    void quickSortCases() {
        int[] a = {5, 2, 9, 1, 5, 6, -3};
        QuickSort.solve(a);
        assertArrayEquals(new int[] {-3, 1, 2, 5, 5, 6, 9}, a);
        int[] empty = {};
        QuickSort.solve(empty);
        assertArrayEquals(new int[] {}, empty);
        int[] sorted = {1, 2, 3, 4};
        QuickSort.solve(sorted);
        assertArrayEquals(new int[] {1, 2, 3, 4}, sorted);
        Random random = new Random(7);
        for (int t = 0; t < 100; t++) {
            int[] x = random.ints(random.nextInt(30), -10, 10).toArray();
            int[] y = x.clone();
            QuickSort.solve(x);
            QuickSort.bruteForce(y);
            assertArrayEquals(y, x);
        }
    }

    @Test
    void fibonacciCases() {
        assertEquals(0, FibonacciSeries.solve(0));
        assertEquals(1, FibonacciSeries.solve(1));
        assertEquals(55, FibonacciSeries.solve(10));
        assertEquals(7540113804746346429L, FibonacciSeries.solve(92));
        assertArrayEquals(new long[] {0, 1, 1, 2, 3, 5, 8}, FibonacciSeries.series(7));
        assertArrayEquals(new long[] {}, FibonacciSeries.series(0));
        assertEquals(55, FibonacciSeries.bruteForce(10));
        assertThrows(IllegalArgumentException.class, () -> FibonacciSeries.solve(-1));
    }

    @Test
    void longestCommonSubsequenceCases() {
        assertEquals(3, LongestCommonSubsequence.solve("abcde", "ace"));
        assertEquals(0, LongestCommonSubsequence.solve("abc", "def"));
        assertEquals(0, LongestCommonSubsequence.solve("", "abc"));
        assertEquals(4, LongestCommonSubsequence.solve("abcd", "abcd"));
        assertEquals(4, LongestCommonSubsequence.solve("AGGTAB", "GXTXAYB"));
        assertEquals(4, LongestCommonSubsequence.bruteForce("AGGTAB", "GXTXAYB"));
    }

    @Test
    void subsetSumCases() {
        assertTrue(SubsetSum.solve(new int[] {3, 34, 4, 12, 5, 2}, 9));
        assertFalse(SubsetSum.solve(new int[] {3, 34, 4, 12, 5, 2}, 30));
        assertTrue(SubsetSum.solve(new int[] {}, 0));
        assertFalse(SubsetSum.solve(new int[] {}, 1));
        assertFalse(SubsetSum.solve(new int[] {5}, 10)); // one number cannot be reused
        assertTrue(SubsetSum.solve(new int[] {0, 7}, 7));
        assertEquals(SubsetSum.bruteForce(new int[] {3, 34, 4, 12, 5, 2}, 9),
                SubsetSum.solve(new int[] {3, 34, 4, 12, 5, 2}, 9));
    }

    @Test
    void rottenOrangesCases() {
        int[][] grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        assertEquals(4, RottenOranges.solve(grid));
        assertEquals(4, RottenOranges.bruteForce(grid));
        assertEquals(2, grid[0][0]); // input untouched
        assertEquals(1, grid[0][1]);
        assertEquals(-1, RottenOranges.solve(new int[][] {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}));
        assertEquals(0, RottenOranges.solve(new int[][] {{0, 2}}));
        assertEquals(0, RottenOranges.solve(new int[][] {{0, 0}}));
        assertEquals(-1, RottenOranges.solve(new int[][] {{1}}));
    }

    @Test
    void shortestPathUnweightedCases() {
        int[][] edges = {{0, 1}, {1, 2}, {0, 3}, {3, 4}, {4, 2}, {5, 6}};
        assertEquals(2, ShortestPathUnweighted.solve(7, edges, 0, 2));
        assertEquals(0, ShortestPathUnweighted.solve(7, edges, 3, 3));
        assertEquals(-1, ShortestPathUnweighted.solve(7, edges, 0, 6));
        assertEquals(1, ShortestPathUnweighted.solve(7, edges, 6, 5));
        assertEquals(2, ShortestPathUnweighted.bruteForce(7, edges, 0, 2));
        assertEquals(-1, ShortestPathUnweighted.bruteForce(7, edges, 0, 6));
    }

    private static LinkedListCycle.ListNode chain(int n) {
        LinkedListCycle.ListNode head = new LinkedListCycle.ListNode(0);
        LinkedListCycle.ListNode tail = head;
        for (int i = 1; i < n; i++) {
            tail.next = new LinkedListCycle.ListNode(i);
            tail = tail.next;
        }
        return head;
    }

    @Test
    void linkedListCycleCases() {
        assertFalse(LinkedListCycle.solve(null));
        assertFalse(LinkedListCycle.solve(chain(1)));
        assertFalse(LinkedListCycle.solve(chain(5)));
        LinkedListCycle.ListNode self = new LinkedListCycle.ListNode(1);
        self.next = self;
        assertTrue(LinkedListCycle.solve(self));
        LinkedListCycle.ListNode head = chain(6);
        LinkedListCycle.ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = head.next.next; // loop back to node 2
        assertTrue(LinkedListCycle.solve(head));
        assertTrue(LinkedListCycle.bruteForce(head));
        assertFalse(LinkedListCycle.bruteForce(chain(4)));
    }

    @Test
    void reverseLinkedListCases() {
        assertNull(ReverseLinkedList.solve(null));
        ReverseLinkedList.ListNode one = new ReverseLinkedList.ListNode(1);
        assertSame(one, ReverseLinkedList.solve(one));
        assertArrayEquals(new int[] {4, 3, 2, 1}, toArray(ReverseLinkedList.solve(build(1, 2, 3, 4))));
        assertArrayEquals(new int[] {3, 2, 1}, toArray(ReverseLinkedList.bruteForce(build(1, 2, 3))));
    }

    private static ReverseLinkedList.ListNode build(int... values) {
        ReverseLinkedList.ListNode dummy = new ReverseLinkedList.ListNode(0);
        ReverseLinkedList.ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ReverseLinkedList.ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static int[] toArray(ReverseLinkedList.ListNode head) {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        for (ReverseLinkedList.ListNode n = head; n != null; n = n.next) {
            list.add(n.val);
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test
    void lowestCommonAncestorBstCases() {
        //         6
        //       /   \
        //      2     8
        //     / \   / \
        //    0   4 7   9
        //       / \
        //      3   5
        LowestCommonAncestorBst.Node root = new LowestCommonAncestorBst.Node(6);
        root.left = new LowestCommonAncestorBst.Node(2);
        root.right = new LowestCommonAncestorBst.Node(8);
        root.left.left = new LowestCommonAncestorBst.Node(0);
        root.left.right = new LowestCommonAncestorBst.Node(4);
        root.left.right.left = new LowestCommonAncestorBst.Node(3);
        root.left.right.right = new LowestCommonAncestorBst.Node(5);
        root.right.left = new LowestCommonAncestorBst.Node(7);
        root.right.right = new LowestCommonAncestorBst.Node(9);
        assertEquals(6, LowestCommonAncestorBst.solve(root, 2, 8).val);
        assertEquals(2, LowestCommonAncestorBst.solve(root, 2, 4).val); // ancestor is one of them
        assertEquals(4, LowestCommonAncestorBst.solve(root, 3, 5).val);
        assertEquals(6, LowestCommonAncestorBst.solve(root, 0, 9).val);
        assertEquals(3, LowestCommonAncestorBst.solve(root, 3, 3).val);
        assertEquals(4, LowestCommonAncestorBst.bruteForce(root, 3, 5).val);
        assertNull(LowestCommonAncestorBst.solve(null, 1, 2));
    }

    @Test
    void slidingTripletSumCases() {
        assertArrayEquals(new int[] {3, 7, 9, 7}, SlidingTripletSum.solve(new int[] {1, 2, 4, 3}));
        assertArrayEquals(new int[] {5}, SlidingTripletSum.solve(new int[] {5}));
        assertArrayEquals(new int[] {}, SlidingTripletSum.solve(new int[] {}));
        assertArrayEquals(new int[] {3, 3}, SlidingTripletSum.solve(new int[] {1, 2}));
        assertArrayEquals(new int[] {-3, -2, -1}, SlidingTripletSum.solve(new int[] {-1, -2, 1}));
        assertArrayEquals(new int[] {3, 7, 9, 7}, SlidingTripletSum.bruteForce(new int[] {1, 2, 4, 3}));
    }

    @Test
    void vowelConsonantPatternCases() {
        // "banana" -> 1 0 1 0 1 0
        assertEquals(3, VowelConsonantPattern.solve("banana", "10"));
        assertEquals(2, VowelConsonantPattern.solve("banana", "101"));
        assertEquals(1, VowelConsonantPattern.solve("banana", "101010"));
        assertEquals(0, VowelConsonantPattern.solve("banana", "11"));
        assertEquals(0, VowelConsonantPattern.solve("ab", "1010"));
        assertEquals(0, VowelConsonantPattern.solve("", "1"));
        assertEquals(3, VowelConsonantPattern.bruteForce("banana", "10"));
        assertEquals(3, VowelConsonantPattern.solve("aei", "0"));
    }

    @Test
    void powerOfTwoPairsCases() {
        // values 1,1,3: (0,0)=2, (0,1)=2, (1,1)=2, (0,2)=4, (1,2)=4
        assertEquals(5, PowerOfTwoPairs.solve(new int[] {1, 1, 3}));
        assertEquals(0, PowerOfTwoPairs.solve(new int[] {}));
        assertEquals(1, PowerOfTwoPairs.solve(new int[] {4})); // 4 + 4 = 8
        assertEquals(0, PowerOfTwoPairs.solve(new int[] {3}));  // 6 is not a power of two
        assertEquals(2, PowerOfTwoPairs.solve(new int[] {Integer.MAX_VALUE, 1})); // MAX+1 = 2^31 and 1+1 = 2
        Random random = new Random(3);
        for (int t = 0; t < 100; t++) {
            int[] nums = random.ints(random.nextInt(25), -5, 40).toArray();
            assertEquals(PowerOfTwoPairs.bruteForce(nums), PowerOfTwoPairs.solve(nums));
        }
    }

    @Test
    void tetrisDropCases() {
        // 3 rows x 5 cols; two empty columns' worth... row 2 has cols 3,4 filled, so dropping at c=0 completes it
        int[][] grid = {
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 1, 1}
        };
        // the block must fit above the floor: needs 3 free rows; columns 0..2 are free -> rows 0..2
        assertEquals(0, TetrisDrop.solve(grid));
        assertEquals(0, TetrisDrop.bruteForce(grid));

        // nothing completes: row has a hole outside the piece
        int[][] hole = {
            {0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 1, 1}
        };
        assertEquals(-1, TetrisDrop.solve(hole));
        assertEquals(-1, TetrisDrop.bruteForce(hole));

        // piece rests on a filled cell; row 4 only completes for c=0? bottom row filled at cols 3..5
        int[][] stack = {
            {0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0},
            {0, 0, 0, 1, 1, 1},
            {1, 1, 1, 1, 1, 1}
        };
        assertEquals(0, TetrisDrop.solve(stack));
        assertEquals(0, TetrisDrop.bruteForce(stack));

        // too tall: no room for the piece
        int[][] full = {
            {1, 1, 1},
            {0, 0, 0},
            {0, 0, 0}
        };
        assertEquals(-1, TetrisDrop.solve(full));
        assertEquals(-1, TetrisDrop.bruteForce(full));

        Random random = new Random(11);
        for (int t = 0; t < 200; t++) {
            int rows = 3 + random.nextInt(5);
            int cols = 3 + random.nextInt(5);
            int[][] g = new int[rows][cols];
            for (int r = rows / 2; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    g[r][c] = random.nextInt(4) == 0 ? 0 : 1;
                }
            }
            assertEquals(TetrisDrop.bruteForce(g), TetrisDrop.solve(g));
        }
    }
}
