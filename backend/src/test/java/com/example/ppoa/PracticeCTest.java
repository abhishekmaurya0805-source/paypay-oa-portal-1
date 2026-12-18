package com.example.ppoa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PracticeCTest {

    @Test
    void countQualifyingPackageCodes() {
        assertEquals(2, CountQualifyingPackageCodes.solve(new int[] {3777, 717, 15, 41}));
        assertEquals(0, CountQualifyingPackageCodes.solve(new int[] {}));
        assertEquals(0, CountQualifyingPackageCodes.solve(new int[] {77, 778})); // two 7s, not divisible by 3
        assertEquals(1, CountQualifyingPackageCodes.solve(new int[] {-7777, 7077})); // -7777 is not divisible by 3; 7077 is and has three 7s
        assertEquals(1, CountQualifyingPackageCodes.solve(new int[] {-717})); // negatives count
        assertEquals(0, CountQualifyingPackageCodes.solve(new int[] {Integer.MIN_VALUE}));
    }

    @Test
    void terminalCommandCounter() {
        String[] session = {"ls", "cp", "mv", "!3", "mv", "!1", "!6"};
        assertArrayEquals(new int[] {1, 3, 3}, TerminalCommandCounter.solve(session));
        assertArrayEquals(new int[] {1, 3, 3}, TerminalCommandCounter.bruteForce(session));
        assertArrayEquals(new int[] {0, 0, 0}, TerminalCommandCounter.solve(new String[] {}));
        assertArrayEquals(new int[] {3, 0, 0}, TerminalCommandCounter.solve(new String[] {"cp", "!1", "!2"}));
        assertThrows(IllegalArgumentException.class, () -> TerminalCommandCounter.solve(new String[] {"!2", "!1"}));
    }
}
