package com.example.ppoa;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/** PP-007: the k most frequent elements (order unspecified). */
public final class TopKFrequent {
    private TopKFrequent() {}

    /** Count, then keep a min-heap of size k: O(n log k) time, O(n) space. */
    public static int[] solve(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int n : nums) {
            counts.merge(n, 1, Integer::sum);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> heap =
                new PriorityQueue<>((a, b) -> Integer.compare(a.getValue(), b.getValue()));
        for (Map.Entry<Integer, Integer> e : counts.entrySet()) {
            heap.add(e);
            if (heap.size() > k) {
                heap.poll();
            }
        }
        int[] result = new int[heap.size()];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = heap.poll().getKey(); // most frequent first
        }
        return result;
    }
}
