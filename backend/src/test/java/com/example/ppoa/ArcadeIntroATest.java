package com.example.ppoa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ArcadeIntroATest {

    @Test
    void arcadeAbsoluteValuesSumMinimization() {
        assertEquals(4, ArcadeAbsoluteValuesSumMinimization.absoluteValuesSumMinimization(new int[] {2, 4, 7}));
        assertEquals(2, ArcadeAbsoluteValuesSumMinimization.absoluteValuesSumMinimization(new int[] {2, 4}));
        assertEquals(-5, ArcadeAbsoluteValuesSumMinimization.absoluteValuesSumMinimization(new int[] {-5}));
        assertEquals(1, ArcadeAbsoluteValuesSumMinimization.absoluteValuesSumMinimization(new int[] {1, 1, 3, 4}));
    }

    @Test
    void arcadeAdd() {
        assertEquals(3, ArcadeAdd.add(1, 2));
        assertEquals(-3, ArcadeAdd.add(-5, 2));
        assertEquals(0, ArcadeAdd.add(0, 0));
    }

    @Test
    void arcadeAddBorder() {
        assertArrayEquals(new String[] {"*****", "*abc*", "*ded*", "*****"},
                ArcadeAddBorder.addBorder(new String[] {"abc", "ded"}));
        assertArrayEquals(new String[] {"***", "*a*", "***"}, ArcadeAddBorder.addBorder(new String[] {"a"}));
    }

    @Test
    void arcadeAdjacentElementsProduct() {
        assertEquals(21, ArcadeAdjacentElementsProduct.adjacentElementsProduct(new int[] {3, 6, -2, -5, 7, 3}));
        assertEquals(6, ArcadeAdjacentElementsProduct.adjacentElementsProduct(new int[] {2, 3}));
        assertEquals(-2, ArcadeAdjacentElementsProduct.adjacentElementsProduct(new int[] {-1, 2, -3, 1}));
        assertEquals(2, ArcadeAdjacentElementsProduct.adjacentElementsProduct(new int[] {-1, -2, 3}));
        assertEquals(-1, ArcadeAdjacentElementsProduct.adjacentElementsProduct(new int[] {-1, 1}));
        assertEquals(0, ArcadeAdjacentElementsProduct.adjacentElementsProduct(new int[] {0, -5, 0}));
    }

    @Test
    void arcadeAllLongestStrings() {
        assertArrayEquals(new String[] {"aba", "vcd", "aba"},
                ArcadeAllLongestStrings.allLongestStrings(new String[] {"aba", "aa", "ad", "vcd", "aba"}));
        assertArrayEquals(new String[] {"a"}, ArcadeAllLongestStrings.allLongestStrings(new String[] {"a"}));
        assertArrayEquals(new String[] {"abc", "cbd"},
                ArcadeAllLongestStrings.allLongestStrings(new String[] {"a", "abc", "cbd"}));
    }

    @Test
    void arcadeAlmostIncreasingSequence() {
        assertFalse(ArcadeAlmostIncreasingSequence.almostIncreasingSequence(new int[] {1, 3, 2, 1}));
        assertTrue(ArcadeAlmostIncreasingSequence.almostIncreasingSequence(new int[] {1, 3, 2}));
        assertFalse(ArcadeAlmostIncreasingSequence.almostIncreasingSequence(new int[] {1, 2, 1, 2}));
        assertTrue(ArcadeAlmostIncreasingSequence.almostIncreasingSequence(new int[] {10, 1, 2, 3, 4, 5}));
        assertTrue(ArcadeAlmostIncreasingSequence.almostIncreasingSequence(new int[] {1, 2, 3, 4, 99, 5}));
        assertFalse(ArcadeAlmostIncreasingSequence.almostIncreasingSequence(new int[] {1, 1, 1, 2, 3}));
        assertTrue(ArcadeAlmostIncreasingSequence.almostIncreasingSequence(new int[] {1, 1}));
        assertTrue(ArcadeAlmostIncreasingSequence.almostIncreasingSequence(new int[] {5}));
        assertTrue(ArcadeAlmostIncreasingSequence.almostIncreasingSequence(new int[] {1, 5, 2, 6}));
    }

    @Test
    void arcadeAlphabeticShift() {
        assertEquals("dsbaz", ArcadeAlphabeticShift.alphabeticShift("crazy"));
        assertEquals("a", ArcadeAlphabeticShift.alphabeticShift("z"));
        assertEquals("b", ArcadeAlphabeticShift.alphabeticShift("a"));
        assertEquals("", ArcadeAlphabeticShift.alphabeticShift(""));
    }

    @Test
    void arcadeAlternatingSums() {
        assertArrayEquals(new int[] {180, 105}, ArcadeAlternatingSums.alternatingSums(new int[] {50, 60, 60, 45, 70}));
        assertArrayEquals(new int[] {100, 0}, ArcadeAlternatingSums.alternatingSums(new int[] {100}));
        assertArrayEquals(new int[] {3, 4}, ArcadeAlternatingSums.alternatingSums(new int[] {1, 4, 2, 0}));
    }

    @Test
    void arcadeAreEquallyStrong() {
        assertTrue(ArcadeAreEquallyStrong.areEquallyStrong(10, 15, 15, 10));
        assertFalse(ArcadeAreEquallyStrong.areEquallyStrong(15, 10, 15, 9));
        assertTrue(ArcadeAreEquallyStrong.areEquallyStrong(10, 5, 10, 5));
        assertFalse(ArcadeAreEquallyStrong.areEquallyStrong(10, 15, 5, 20));
        assertTrue(ArcadeAreEquallyStrong.areEquallyStrong(10, 10, 10, 10));
    }

    @Test
    void arcadeAreSimilar() {
        assertTrue(ArcadeAreSimilar.areSimilar(new int[] {1, 2, 3}, new int[] {1, 2, 3}));
        assertTrue(ArcadeAreSimilar.areSimilar(new int[] {1, 2, 3}, new int[] {2, 1, 3}));
        assertFalse(ArcadeAreSimilar.areSimilar(new int[] {1, 2, 2}, new int[] {2, 1, 1}));
        assertTrue(ArcadeAreSimilar.areSimilar(new int[] {1, 2, 1, 2}, new int[] {2, 1, 1, 2}));
        assertFalse(ArcadeAreSimilar.areSimilar(new int[] {1, 2, 3}, new int[] {3, 1, 2}));
    }

    @Test
    void arcadeArrayChange() {
        assertEquals(3, ArcadeArrayChange.arrayChange(new int[] {1, 1, 1}));
        assertEquals(5, ArcadeArrayChange.arrayChange(new int[] {-1000, 0, -2, 0}));
        assertEquals(0, ArcadeArrayChange.arrayChange(new int[] {1, 2, 3}));
        assertEquals(0, ArcadeArrayChange.arrayChange(new int[] {7}));
        assertEquals(13, ArcadeArrayChange.arrayChange(new int[] {2, 3, 3, 5, 5, 5, 4, 12, 12, 10, 15}));
    }

    @Test
    void arcadeArrayMaxConsecutiveSum() {
        assertEquals(8, ArcadeArrayMaxConsecutiveSum.arrayMaxConsecutiveSum(new int[] {2, 3, 5, 1, 6}, 2));
        assertEquals(17, ArcadeArrayMaxConsecutiveSum.arrayMaxConsecutiveSum(new int[] {2, 3, 5, 1, 6}, 5));
        assertEquals(6, ArcadeArrayMaxConsecutiveSum.arrayMaxConsecutiveSum(new int[] {2, 3, 5, 1, 6}, 1));
        assertEquals(-3, ArcadeArrayMaxConsecutiveSum.arrayMaxConsecutiveSum(new int[] {-5, -3, -4}, 1));
    }

    @Test
    void arcadeArrayMaximalAdjacentDifference() {
        assertEquals(3, ArcadeArrayMaximalAdjacentDifference.arrayMaximalAdjacentDifference(new int[] {2, 4, 1, 0}));
        assertEquals(5, ArcadeArrayMaximalAdjacentDifference.arrayMaximalAdjacentDifference(new int[] {-5, 0}));
        assertEquals(0, ArcadeArrayMaximalAdjacentDifference.arrayMaximalAdjacentDifference(new int[] {4, 4, 4}));
    }

    @Test
    void arcadeArrayReplace() {
        assertArrayEquals(new int[] {3, 2, 3},
                ArcadeArrayReplace.arrayReplace(new int[] {1, 2, 1}, 1, 3));
        assertArrayEquals(new int[] {1, 2, 3}, ArcadeArrayReplace.arrayReplace(new int[] {1, 2, 3}, 9, 0));
        assertArrayEquals(new int[] {0, 0}, ArcadeArrayReplace.arrayReplace(new int[] {5, 5}, 5, 0));
    }

    @Test
    void arcadeAvoidObstacles() {
        assertEquals(4, ArcadeAvoidObstacles.avoidObstacles(new int[] {5, 3, 6, 7, 9}));
        assertEquals(2, ArcadeAvoidObstacles.avoidObstacles(new int[] {1, 3}));
        assertEquals(6, ArcadeAvoidObstacles.avoidObstacles(new int[] {5, 8, 9, 13, 14}));
        assertEquals(7, ArcadeAvoidObstacles.avoidObstacles(new int[] {1, 4, 10, 6, 2}));
        assertEquals(4, ArcadeAvoidObstacles.avoidObstacles(new int[] {2, 3}));
    }

    @Test
    void arcadeBishopAndPawn() {
        assertTrue(ArcadeBishopAndPawn.bishopAndPawn("a1", "c3"));
        assertFalse(ArcadeBishopAndPawn.bishopAndPawn("h1", "h3"));
        assertFalse(ArcadeBishopAndPawn.bishopAndPawn("a5", "b3"));
        assertTrue(ArcadeBishopAndPawn.bishopAndPawn("g1", "f2"));
        assertTrue(ArcadeBishopAndPawn.bishopAndPawn("h8", "a1"));
    }

    @Test
    void arcadeBoxBlur() {
        assertArrayEquals(new int[][] {{1}},
                ArcadeBoxBlur.boxBlur(new int[][] {{1, 1, 1}, {1, 7, 1}, {1, 1, 1}}));
        assertArrayEquals(new int[][] {{5, 4}, {4, 4}},
                ArcadeBoxBlur.boxBlur(new int[][] {{7, 4, 0, 1}, {5, 6, 2, 2}, {6, 10, 7, 8}, {1, 4, 2, 0}}));
        assertArrayEquals(new int[][] {{0}}, ArcadeBoxBlur.boxBlur(new int[][] {{0, 0, 0}, {0, 0, 0}, {0, 0, 8}}));
    }

    @Test
    void arcadeBuildPalindrome() {
        assertEquals("abcdcba", ArcadeBuildPalindrome.buildPalindrome("abcdc"));
        assertEquals("abba", ArcadeBuildPalindrome.buildPalindrome("abba"));
        assertEquals("abaaba", ArcadeBuildPalindrome.buildPalindrome("abaa"));
        assertEquals("abaaba", ArcadeBuildPalindrome.buildPalindrome("abaab"));
        assertEquals("a", ArcadeBuildPalindrome.buildPalindrome("a"));
        assertEquals("abcba", ArcadeBuildPalindrome.buildPalindrome("abc"));
    }

    @Test
    void arcadeCenturyFromYear() {
        assertEquals(20, ArcadeCenturyFromYear.centuryFromYear(1905));
        assertEquals(17, ArcadeCenturyFromYear.centuryFromYear(1700));
        assertEquals(1, ArcadeCenturyFromYear.centuryFromYear(1));
        assertEquals(1, ArcadeCenturyFromYear.centuryFromYear(100));
        assertEquals(2, ArcadeCenturyFromYear.centuryFromYear(101));
        assertEquals(21, ArcadeCenturyFromYear.centuryFromYear(2001));
    }

    @Test
    void arcadeCheckPalindrome() {
        assertTrue(ArcadeCheckPalindrome.checkPalindrome("aabaa"));
        assertFalse(ArcadeCheckPalindrome.checkPalindrome("abac"));
        assertTrue(ArcadeCheckPalindrome.checkPalindrome("a"));
        assertTrue(ArcadeCheckPalindrome.checkPalindrome("zzzazzazzz"));
        assertFalse(ArcadeCheckPalindrome.checkPalindrome("abcd"));
        assertTrue(ArcadeCheckPalindrome.checkPalindrome("abba"));
    }
}
