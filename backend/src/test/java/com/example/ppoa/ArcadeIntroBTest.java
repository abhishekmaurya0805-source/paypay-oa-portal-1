package com.example.ppoa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ArcadeIntroBTest {

    @Test
    void arcadeChessBoardCellColor() {
        assertTrue(ArcadeChessBoardCellColor.solve("A1", "C3"));
        assertFalse(ArcadeChessBoardCellColor.solve("A1", "H3"));
        assertFalse(ArcadeChessBoardCellColor.solve("A1", "A2"));
        assertTrue(ArcadeChessBoardCellColor.solve("A1", "A1"));
        assertTrue(ArcadeChessBoardCellColor.solve("H8", "A1"));
    }

    @Test
    void arcadeChessKnight() {
        assertEquals(2, ArcadeChessKnight.solve("a1"));
        assertEquals(6, ArcadeChessKnight.solve("c2"));
        assertEquals(8, ArcadeChessKnight.solve("d4"));
        assertEquals(2, ArcadeChessKnight.solve("h8"));
        assertEquals(3, ArcadeChessKnight.solve("a2"));
    }

    @Test
    void arcadeCircleOfNumbers() {
        assertEquals(5, ArcadeCircleOfNumbers.solve(10, 0));
        assertEquals(0, ArcadeCircleOfNumbers.solve(10, 5));
        assertEquals(2, ArcadeCircleOfNumbers.solve(4, 0));
        assertEquals(1, ArcadeCircleOfNumbers.solve(2, 0));
    }

    @Test
    void arcadeCommonCharacterCount() {
        assertEquals(3, ArcadeCommonCharacterCount.solve("aabcc", "adcaa"));
        assertEquals(3, ArcadeCommonCharacterCount.solve("abca", "xyzbac"));
        assertEquals(0, ArcadeCommonCharacterCount.solve("abc", "xyz"));
        assertEquals(1, ArcadeCommonCharacterCount.solve("a", "aaaa"));
        assertEquals(0, ArcadeCommonCharacterCount.solve("", "abc"));
    }

    @Test
    void arcadeDeleteDigit() {
        assertEquals(52, ArcadeDeleteDigit.solve(152));
        assertEquals(101, ArcadeDeleteDigit.solve(1001));
        assertEquals(1, ArcadeDeleteDigit.solve(10));
        assertEquals(2, ArcadeDeleteDigit.solve(12) );
        assertEquals(99, ArcadeDeleteDigit.solve(999));
        assertEquals(9, ArcadeDeleteDigit.solve(19));
    }

    @Test
    void arcadeDepositProfit() {
        assertEquals(3, ArcadeDepositProfit.solve(100, 20, 170));
        assertEquals(10, ArcadeDepositProfit.solve(100, 1, 110));
        assertEquals(0, ArcadeDepositProfit.solve(100, 5, 100));
        assertEquals(1, ArcadeDepositProfit.solve(100, 50, 150));
    }

    @Test
    void arcadeDifferentSquares() {
        assertEquals(6, ArcadeDifferentSquares.solve(new int[][] {{1, 2, 1}, {2, 2, 2}, {2, 2, 2}, {1, 2, 3}, {2, 2, 1}}));
        assertEquals(1, ArcadeDifferentSquares.solve(new int[][] {{9, 9, 9, 9, 9}, {9, 9, 9, 9, 9}, {9, 9, 9, 9, 9}, {9, 9, 9, 9, 9}, {9, 9, 9, 9, 9}, {9, 9, 9, 9, 9}}));
        assertEquals(0, ArcadeDifferentSquares.solve(new int[][] {{3}}));
        assertEquals(0, ArcadeDifferentSquares.solve(new int[][] {{1, 2, 3}}));
        assertEquals(2, ArcadeDifferentSquares.solve(new int[][] {{1, 2, 1}, {2, 2, 2}}));
    }

    @Test
    void arcadeDifferentSymbolsNaive() {
        assertEquals(3, ArcadeDifferentSymbolsNaive.solve("cabca"));
        assertEquals(1, ArcadeDifferentSymbolsNaive.solve("aaaa"));
        assertEquals(26, ArcadeDifferentSymbolsNaive.solve("abcdefghijklmnopqrstuvwxyz"));
        assertEquals(0, ArcadeDifferentSymbolsNaive.solve(""));
    }

    @Test
    void arcadeDigitDegree() {
        assertEquals(1, ArcadeDigitDegree.solve(100));
        assertEquals(2, ArcadeDigitDegree.solve(91));
        assertEquals(0, ArcadeDigitDegree.solve(5));
        assertEquals(1, ArcadeDigitDegree.solve(10) + 0 - 0);
        assertEquals(2, ArcadeDigitDegree.solve(99));
    }

    @Test
    void arcadeDigitsProduct() {
        assertEquals(26, ArcadeDigitsProduct.solve(12));
        assertEquals(-1, ArcadeDigitsProduct.solve(19));
        assertEquals(10, ArcadeDigitsProduct.solve(0));
        assertEquals(1, ArcadeDigitsProduct.solve(1));
        assertEquals(9, ArcadeDigitsProduct.solve(9));
        assertEquals(3558, ArcadeDigitsProduct.solve(600));
        assertEquals(-1, ArcadeDigitsProduct.solve(11));
    }

    @Test
    void arcadeElectionsWinners() {
        assertEquals(2, ArcadeElectionsWinners.solve(new int[] {2, 3, 5, 2}, 3));
        assertEquals(0, ArcadeElectionsWinners.solve(new int[] {1, 3, 3, 1, 1}, 0));
        assertEquals(1, ArcadeElectionsWinners.solve(new int[] {5, 1, 3, 4, 1}, 0));
        assertEquals(0, ArcadeElectionsWinners.solve(new int[] {2, 2}, 0));
        assertEquals(1, ArcadeElectionsWinners.solve(new int[] {5, 1}, 3));
        assertEquals(2, ArcadeElectionsWinners.solve(new int[] {4, 4}, 1));
    }

    @Test
    void arcadeEvenDigitsOnly() {
        assertTrue(ArcadeEvenDigitsOnly.solve(248622));
        assertFalse(ArcadeEvenDigitsOnly.solve(642386));
        assertTrue(ArcadeEvenDigitsOnly.solve(8));
        assertFalse(ArcadeEvenDigitsOnly.solve(7));
        assertTrue(ArcadeEvenDigitsOnly.solve(2000));
    }

    @Test
    void arcadeExtractEachKth() {
        assertArrayEquals(new int[] {1, 2, 4, 5, 7, 8, 10},
                ArcadeExtractEachKth.solve(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 3));
        assertArrayEquals(new int[] {}, ArcadeExtractEachKth.solve(new int[] {1, 2, 3}, 1));
        assertArrayEquals(new int[] {1, 2, 3}, ArcadeExtractEachKth.solve(new int[] {1, 2, 3}, 10));
        assertArrayEquals(new int[] {1}, ArcadeExtractEachKth.solve(new int[] {1, 2}, 2));
        assertArrayEquals(new int[] {}, ArcadeExtractEachKth.solve(new int[] {}, 2));
    }

    @Test
    void arcadeFileNaming() {
        assertArrayEquals(new String[] {"doc", "doc(1)", "image", "doc(1)(1)", "doc(2)"},
                ArcadeFileNaming.solve(new String[] {"doc", "doc", "image", "doc(1)", "doc"}));
        assertArrayEquals(new String[] {"a", "a(1)", "a(2)", "a(3)"},
                ArcadeFileNaming.solve(new String[] {"a", "a", "a", "a"}));
        assertArrayEquals(new String[] {"a(1)", "a", "a(2)"},
                ArcadeFileNaming.solve(new String[] {"a(1)", "a", "a"}) );
        assertArrayEquals(new String[] {}, ArcadeFileNaming.solve(new String[] {}));
    }

    @Test
    void arcadeFindEmailDomain() {
        assertEquals("example.com", ArcadeFindEmailDomain.solve("prettyandsimple@example.com"));
        assertEquals("example.org", ArcadeFindEmailDomain.solve("<>[]:,;@\"!#$%&*+-/=?^_`{}| ~.a\"@example.org"));
        assertEquals("a.b", ArcadeFindEmailDomain.solve("x@a.b"));
        assertEquals("y.com", ArcadeFindEmailDomain.solve("\"a@b\"@y.com"));
    }

    @Test
    void arcadeFirstDigit() {
        assertEquals('1', ArcadeFirstDigit.solve("var_1__Int"));
        assertEquals('2', ArcadeFirstDigit.solve("q2q-q"));
        assertEquals('0', ArcadeFirstDigit.solve("0ss"));
        assertEquals('9', ArcadeFirstDigit.solve("abc9"));
    }

    @Test
    void arcadeGrowingPlant() {
        assertEquals(10, ArcadeGrowingPlant.solve(100, 10, 910));
        assertEquals(1, ArcadeGrowingPlant.solve(10, 9, 4));
        assertEquals(1, ArcadeGrowingPlant.solve(10, 9, 10));
        assertEquals(2, ArcadeGrowingPlant.solve(10, 9, 11));
        assertEquals(3, ArcadeGrowingPlant.solve(5, 2, 10));
    }

    @Test
    void arcadeIsBeautifulString() {
        assertTrue(ArcadeIsBeautifulString.solve("bbbaacdafe"));
        assertFalse(ArcadeIsBeautifulString.solve("aabbb"));
        assertFalse(ArcadeIsBeautifulString.solve("bbc"));
        assertTrue(ArcadeIsBeautifulString.solve(""));
        assertTrue(ArcadeIsBeautifulString.solve("abcdefghijklmnopqrstuvwxyz"));
        assertFalse(ArcadeIsBeautifulString.solve("b"));
    }

    @Test
    void arcadeIsDigit() {
        assertTrue(ArcadeIsDigit.solve('0'));
        assertTrue(ArcadeIsDigit.solve('9'));
        assertFalse(ArcadeIsDigit.solve('-'));
        assertFalse(ArcadeIsDigit.solve('a'));
        assertFalse(ArcadeIsDigit.solve('/'));
        assertFalse(ArcadeIsDigit.solve(':'));
    }

    @Test
    void arcadeIsIPv4Address() {
        assertTrue(ArcadeIsIPv4Address.solve("172.16.254.1"));
        assertTrue(ArcadeIsIPv4Address.solve("0.254.255.0"));
        assertTrue(ArcadeIsIPv4Address.solve("01.233.161.131"));
        assertFalse(ArcadeIsIPv4Address.solve("172.316.254.1"));
        assertFalse(ArcadeIsIPv4Address.solve(".254.255.0"));
        assertFalse(ArcadeIsIPv4Address.solve("1.1.1.1a"));
        assertFalse(ArcadeIsIPv4Address.solve("1.1.1.1."));
        assertFalse(ArcadeIsIPv4Address.solve("1.1.1"));
        assertFalse(ArcadeIsIPv4Address.solve(""));
        assertFalse(ArcadeIsIPv4Address.solve("1.23.256.255"));
    }
}
