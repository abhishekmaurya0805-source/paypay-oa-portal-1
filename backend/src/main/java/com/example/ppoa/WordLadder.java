package com.example.ppoa;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/** PP-046: shortest word-by-word transformation, changing one letter per step. */
public final class WordLadder {
    private WordLadder() {}

    /**
     * Returns the number of words in the shortest sequence from begin to end
     * (both counted), where every step changes exactly one letter and every
     * word after begin must be in wordList. Returns 0 if impossible.
     */
    public static int ladderLength(String begin, String end, List<String> wordList) {
        Set<String> unused = new HashSet<>(wordList);
        if (!unused.contains(end)) {
            return 0;
        }
        Queue<String> queue = new ArrayDeque<>();
        queue.add(begin);
        int steps = 1; // the begin word itself counts
        while (!queue.isEmpty()) {
            // Process one BFS level (all words reachable in the same number of steps).
            for (int count = queue.size(); count > 0; count--) {
                String word = queue.poll();
                if (word.equals(end)) {
                    return steps;
                }
                char[] letters = word.toCharArray();
                for (int i = 0; i < letters.length; i++) {
                    char original = letters[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        letters[i] = c;
                        String next = new String(letters);
                        if (unused.remove(next)) { // remove so we never visit it twice
                            queue.add(next);
                        }
                    }
                    letters[i] = original;
                }
            }
            steps++;
        }
        return 0;
    }
}
