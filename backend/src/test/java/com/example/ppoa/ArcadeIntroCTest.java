package com.example.ppoa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ArcadeIntroCTest {

    @Test
    void arcadeIsLucky() {
        assertTrue(ArcadeIsLucky.isLucky(1230));
        assertFalse(ArcadeIsLucky.isLucky(239017));
        assertTrue(ArcadeIsLucky.isLucky(11));
        assertTrue(ArcadeIsLucky.isLucky(1001));
        assertFalse(ArcadeIsLucky.isLucky(10));
    }

    @Test
    void arcadeIsMac48Address() {
        assertTrue(ArcadeIsMac48Address.isMAC48Address("00-1B-63-84-45-E6"));
        assertFalse(ArcadeIsMac48Address.isMAC48Address("Z1-1B-63-84-45-E6"));
        assertFalse(ArcadeIsMac48Address.isMAC48Address("not a MAC-48 address"));
        assertFalse(ArcadeIsMac48Address.isMAC48Address("00-1B-63-84-45"));
        assertFalse(ArcadeIsMac48Address.isMAC48Address("00:1B:63:84:45:E6"));
        assertFalse(ArcadeIsMac48Address.isMAC48Address("00-1b-63-84-45-e6"));
    }

    @Test
    void arcadeKnapsackLight() {
        assertEquals(10, ArcadeKnapsackLight.knapsackLight(10, 5, 6, 4, 8));
        assertEquals(16, ArcadeKnapsackLight.knapsackLight(10, 5, 6, 4, 9));
        assertEquals(0, ArcadeKnapsackLight.knapsackLight(5, 10, 7, 10, 3));
        assertEquals(7, ArcadeKnapsackLight.knapsackLight(5, 3, 7, 4, 6));
    }

    @Test
    void arcadeLineEncoding() {
        assertEquals("2a3bc", ArcadeLineEncoding.lineEncoding("aabbbc"));
        assertEquals("abc", ArcadeLineEncoding.lineEncoding("abc"));
        assertEquals("", ArcadeLineEncoding.lineEncoding(""));
        assertEquals("a", ArcadeLineEncoding.lineEncoding("a"));
        assertEquals("10z", ArcadeLineEncoding.lineEncoding("zzzzzzzzzz"));
    }

    @Test
    void arcadeLongestDigitsPrefix() {
        assertEquals("123", ArcadeLongestDigitsPrefix.longestDigitsPrefix("123aa1"));
        assertEquals("", ArcadeLongestDigitsPrefix.longestDigitsPrefix("abc1"));
        assertEquals("0123456789", ArcadeLongestDigitsPrefix.longestDigitsPrefix("0123456789"));
        assertEquals("", ArcadeLongestDigitsPrefix.longestDigitsPrefix(""));
    }

    @Test
    void arcadeLongestWord() {
        assertEquals("Ready", ArcadeLongestWord.longestWord("Ready, set, go!"));
        assertEquals("abc", ArcadeLongestWord.longestWord("abc de fgh"));
        assertEquals("ab", ArcadeLongestWord.longestWord("ab-cd"));
        assertEquals("Hello", ArcadeLongestWord.longestWord("12Hello3 x"));
        assertEquals("", ArcadeLongestWord.longestWord("123 !!"));
    }

    @Test
    void arcadeMakeArrayConsecutive2() {
        assertEquals(3, ArcadeMakeArrayConsecutive2.makeArrayConsecutive2(new int[] {6, 2, 3, 8}));
        assertEquals(0, ArcadeMakeArrayConsecutive2.makeArrayConsecutive2(new int[] {5}));
        assertEquals(0, ArcadeMakeArrayConsecutive2.makeArrayConsecutive2(new int[] {2, 3, 4}));
        assertEquals(2, ArcadeMakeArrayConsecutive2.makeArrayConsecutive2(new int[] {0, 3}));
    }

    @Test
    void arcadeMatrixElementsSum() {
        assertEquals(9, ArcadeMatrixElementsSum.matrixElementsSum(
                new int[][] {{0, 1, 1, 2}, {0, 5, 0, 0}, {2, 0, 3, 3}}));
        assertEquals(9, ArcadeMatrixElementsSum.matrixElementsSum(new int[][] {{1, 1, 1}, {2, 2, 2}}) );
        assertEquals(0, ArcadeMatrixElementsSum.matrixElementsSum(new int[][] {{0}}));
        assertEquals(5, ArcadeMatrixElementsSum.matrixElementsSum(new int[][] {{5}}));
    }

    @Test
    void arcadeMessageFromBinaryCode() {
        assertEquals("CodeSignal", ArcadeMessageFromBinaryCode.messageFromBinaryCode(
                "01000011011011110110010001100101010100110110100101100111011011100110000101101100"));
        assertEquals("A", ArcadeMessageFromBinaryCode.messageFromBinaryCode("01000001"));
        assertEquals("", ArcadeMessageFromBinaryCode.messageFromBinaryCode(""));
    }

    @Test
    void arcadeMinesweeper() {
        boolean[][] field = {{true, false, false}, {false, true, false}, {false, false, false}};
        assertArrayEquals(new int[][] {{1, 2, 1}, {2, 1, 1}, {1, 1, 1}},
                ArcadeMinesweeper.minesweeper(field));
        assertArrayEquals(new int[][] {{0}}, ArcadeMinesweeper.minesweeper(new boolean[][] {{true}}));
        assertArrayEquals(new int[][] {{1, 1}, {1, 0}},
                ArcadeMinesweeper.minesweeper(new boolean[][] {{false, false}, {false, true}}));
    }

    @Test
    void arcadePalindromeRearranging() {
        assertTrue(ArcadePalindromeRearranging.palindromeRearranging("aabb"));
        assertTrue(ArcadePalindromeRearranging.palindromeRearranging("abbcabb"));
        assertTrue(ArcadePalindromeRearranging.palindromeRearranging("abcabc") );
        assertFalse(ArcadePalindromeRearranging.palindromeRearranging("abc"));
        assertTrue(ArcadePalindromeRearranging.palindromeRearranging("a"));
        assertTrue(ArcadePalindromeRearranging.palindromeRearranging("zyyzzzzz"));
    }

    @Test
    void arcadeReverseInParentheses() {
        assertEquals("rab", ArcadeReverseInParentheses.reverseInParentheses("(bar)"));
        assertEquals("foorabbaz", ArcadeReverseInParentheses.reverseInParentheses("foo(bar)baz"));
        assertEquals("abc", ArcadeReverseInParentheses.reverseInParentheses("abc"));
        assertEquals("", ArcadeReverseInParentheses.reverseInParentheses("()"));
        assertEquals("foobazrabblim", ArcadeReverseInParentheses.reverseInParentheses("foo(bar(baz))blim"));
    }

    @Test
    void arcadeShapeArea() {
        assertEquals(1, ArcadeShapeArea.shapeArea(1));
        assertEquals(5, ArcadeShapeArea.shapeArea(2));
        assertEquals(13, ArcadeShapeArea.shapeArea(3));
        assertEquals(25, ArcadeShapeArea.shapeArea(4));
    }

    @Test
    void arcadeSortByHeight() {
        assertArrayEquals(new int[] {-1, 150, 160, 170, -1, -1, 180, 190},
                ArcadeSortByHeight.sortByHeight(new int[] {-1, 150, 190, 170, -1, -1, 160, 180}));
        assertArrayEquals(new int[] {-1, -1}, ArcadeSortByHeight.sortByHeight(new int[] {-1, -1}));
        assertArrayEquals(new int[] {1, 2, 3}, ArcadeSortByHeight.sortByHeight(new int[] {3, 2, 1}));
    }

    @Test
    void arcadeSpiralNumbers() {
        assertArrayEquals(new int[][] {{1}}, ArcadeSpiralNumbers.spiralNumbers(1));
        assertArrayEquals(new int[][] {{1, 2}, {4, 3}}, ArcadeSpiralNumbers.spiralNumbers(2));
        assertArrayEquals(new int[][] {{1, 2, 3}, {8, 9, 4}, {7, 6, 5}}, ArcadeSpiralNumbers.spiralNumbers(3));
        assertArrayEquals(new int[][] {{1, 2, 3, 4}, {12, 13, 14, 5}, {11, 16, 15, 6}, {10, 9, 8, 7}},
                ArcadeSpiralNumbers.spiralNumbers(4));
    }

    @Test
    void arcadeStringsRearrangement() {
        assertFalse(ArcadeStringsRearrangement.stringsRearrangement(new String[] {"aba", "bbb", "bab"}));
        assertTrue(ArcadeStringsRearrangement.stringsRearrangement(new String[] {"ab", "bb", "aa"}));
        assertTrue(ArcadeStringsRearrangement.stringsRearrangement(new String[] {"abc", "abx", "axx", "abx", "abc"}));
        assertFalse(ArcadeStringsRearrangement.stringsRearrangement(new String[] {"abc", "abx", "axx", "abc"}));
        assertTrue(ArcadeStringsRearrangement.stringsRearrangement(new String[] {"a", "b"}));
    }

    @Test
    void arcadeSudoku() {
        int[][] valid = {
            {1, 3, 2, 5, 4, 6, 9, 8, 7}, {4, 6, 5, 8, 7, 9, 3, 2, 1}, {7, 9, 8, 2, 1, 3, 6, 5, 4},
            {9, 2, 1, 4, 3, 5, 8, 7, 6}, {3, 5, 4, 7, 6, 8, 2, 1, 9}, {6, 8, 7, 1, 9, 2, 5, 4, 3},
            {5, 7, 6, 9, 8, 1, 4, 3, 2}, {2, 4, 3, 6, 5, 7, 1, 9, 8}, {8, 1, 9, 3, 2, 4, 7, 6, 5}};
        assertTrue(ArcadeSudoku.sudoku(valid));
        // break a row/column duplicate
        int[][] bad = new int[9][];
        for (int i = 0; i < 9; i++) {
            bad[i] = valid[i].clone();
        }
        bad[0][0] = 3;
        assertFalse(ArcadeSudoku.sudoku(bad));
        // rows and columns are fine (cyclic shifts) but boxes repeat
        int[][] boxBad = new int[9][9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                boxBad[r][c] = (r + c) % 9 + 1;
            }
        }
        assertFalse(ArcadeSudoku.sudoku(boxBad));
    }

    @Test
    void arcadeSumUpNumbers() {
        assertEquals(14, ArcadeSumUpNumbers.sumUpNumbers("2 apples, 12 oranges"));
        assertEquals(123, ArcadeSumUpNumbers.sumUpNumbers("abc123"));
        assertEquals(0, ArcadeSumUpNumbers.sumUpNumbers("no digits"));
        assertEquals(4, ArcadeSumUpNumbers.sumUpNumbers("1a1b1c1"));
        assertEquals(0, ArcadeSumUpNumbers.sumUpNumbers(""));
    }

    @Test
    void arcadeValidTime() {
        assertTrue(ArcadeValidTime.validTime("13:58"));
        assertFalse(ArcadeValidTime.validTime("25:51"));
        assertFalse(ArcadeValidTime.validTime("02:76"));
        assertTrue(ArcadeValidTime.validTime("00:00"));
        assertTrue(ArcadeValidTime.validTime("23:59"));
        assertFalse(ArcadeValidTime.validTime("24:00"));
        assertFalse(ArcadeValidTime.validTime("1a:30"));
    }

    @Test
    void arcadeVariableName() {
        assertTrue(ArcadeVariableName.variableName("var_1__Int"));
        assertFalse(ArcadeVariableName.variableName("qq-q"));
        assertFalse(ArcadeVariableName.variableName("2w2"));
        assertTrue(ArcadeVariableName.variableName("_"));
        assertFalse(ArcadeVariableName.variableName(""));
        assertFalse(ArcadeVariableName.variableName("a b"));
    }

    @Test
    void arcadeLateRide() {
        assertEquals(4, ArcadeLateRide.lateRide(240));
        assertEquals(14, ArcadeLateRide.lateRide(808));
        assertEquals(0, ArcadeLateRide.lateRide(0));
        assertEquals(19, ArcadeLateRide.lateRide(1439));
    }

    @Test
    void arcadePhoneCall() {
        assertEquals(14, ArcadePhoneCall.phoneCall(3, 1, 2, 20));
        assertEquals(0, ArcadePhoneCall.phoneCall(5, 1, 1, 4));
        assertEquals(11, ArcadePhoneCall.phoneCall(1, 1, 1, 11));
        assertEquals(11, ArcadePhoneCall.phoneCall(1, 1, 2, 12));
    }

    @Test
    void arcadeTennisSet() {
        assertTrue(ArcadeTennisSet.tennisSet(3, 6));
        assertFalse(ArcadeTennisSet.tennisSet(8, 5));
        assertFalse(ArcadeTennisSet.tennisSet(6, 5));
        assertTrue(ArcadeTennisSet.tennisSet(7, 5));
        assertTrue(ArcadeTennisSet.tennisSet(6, 7));
        assertFalse(ArcadeTennisSet.tennisSet(7, 4));
        assertTrue(ArcadeTennisSet.tennisSet(0, 6));
    }

    @Test
    void arcadeMetroCard() {
        assertArrayEquals(new int[] {28, 30, 31}, ArcadeMetroCard.metroCard(31));
        assertArrayEquals(new int[] {31}, ArcadeMetroCard.metroCard(30));
        assertArrayEquals(new int[] {31}, ArcadeMetroCard.metroCard(28));
    }

    @Test
    void arcadeWillYou() {
        assertFalse(ArcadeWillYou.willYou(true, true, true));
        assertTrue(ArcadeWillYou.willYou(true, true, false));
        assertTrue(ArcadeWillYou.willYou(false, true, true));
        assertFalse(ArcadeWillYou.willYou(false, false, false));
        assertTrue(ArcadeWillYou.willYou(false, false, true));
    }
}
