package com.example.ppoa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/** PP-035: shortest distance from one source to every node in a weighted directed graph. */
public final class Dijkstra {
    private Dijkstra() {}

    /**
     * @param n number of nodes, labelled 0..n-1
     * @param edges each edge is {from, to, weight}; weight must be >= 0
     * @return dist[i] = shortest distance from source to i, or -1 if i is unreachable
     */
    public static int[] solve(int n, int[][] edges, int source) {
        // Build an adjacency list: graph.get(u) holds {v, weight} pairs.
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            if (e[2] < 0) {
                throw new IllegalArgumentException("negative weight");
            }
            graph.get(e[0]).add(new int[] {e[1], e[2]});
        }

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE); // "infinity" = not reached yet
        dist[source] = 0;

        // Queue holds {node, distanceWhenQueued}; smallest distance comes out first.
        PriorityQueue<long[]> queue = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        queue.add(new long[] {source, 0});

        while (!queue.isEmpty()) {
            long[] current = queue.poll();
            int u = (int) current[0];
            long d = current[1];
            if (d > dist[u]) {
                continue; // stale entry: we already found a shorter way to u
            }
            for (int[] edge : graph.get(u)) {
                int v = edge[0];
                long candidate = d + edge[1];
                if (candidate < dist[v]) { // found a shorter route to v
                    dist[v] = candidate;
                    queue.add(new long[] {v, candidate});
                }
            }
        }

        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = dist[i] == Long.MAX_VALUE ? -1 : (int) dist[i];
        }
        return result;
    }

    /** Bellman-Ford style reference: relax every edge n-1 times. O(n * E). */
    public static int[] bruteForce(int n, int[][] edges, int source) {
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[source] = 0;
        for (int round = 0; round < n - 1; round++) {
            for (int[] e : edges) {
                if (dist[e[0]] != Long.MAX_VALUE && dist[e[0]] + e[2] < dist[e[1]]) {
                    dist[e[1]] = dist[e[0]] + e[2];
                }
            }
        }
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = dist[i] == Long.MAX_VALUE ? -1 : (int) dist[i];
        }
        return result;
    }
}
