package com.example.ppoa;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/** PP-027: fewest edges between two nodes of an undirected, unweighted graph (or -1). */
public final class ShortestPathUnweighted {
    private ShortestPathUnweighted() {}

    /** BFS from the source: the first time we reach a node is via the fewest edges. O(V + E). */
    public static int solve(int nodeCount, int[][] edges, int source, int target) {
        List<List<Integer>> adjacency = new ArrayList<>();
        for (int i = 0; i < nodeCount; i++) {
            adjacency.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adjacency.get(edge[0]).add(edge[1]);
            adjacency.get(edge[1]).add(edge[0]);
        }
        int[] distance = new int[nodeCount];
        Arrays.fill(distance, -1); // -1 means not visited yet
        distance[source] = 0;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            if (node == target) {
                return distance[node];
            }
            for (int next : adjacency.get(node)) {
                if (distance[next] == -1) {
                    distance[next] = distance[node] + 1;
                    queue.add(next);
                }
            }
        }
        return -1;
    }

    /** Try every simple path with DFS and keep the shortest. Exponential in the worst case. */
    public static int bruteForce(int nodeCount, int[][] edges, int source, int target) {
        List<List<Integer>> adjacency = new ArrayList<>();
        for (int i = 0; i < nodeCount; i++) {
            adjacency.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adjacency.get(edge[0]).add(edge[1]);
            adjacency.get(edge[1]).add(edge[0]);
        }
        boolean[] onPath = new boolean[nodeCount];
        return dfs(adjacency, source, target, onPath);
    }

    private static int dfs(List<List<Integer>> adjacency, int node, int target, boolean[] onPath) {
        if (node == target) {
            return 0;
        }
        onPath[node] = true;
        int best = -1;
        for (int next : adjacency.get(node)) {
            if (!onPath[next]) {
                int sub = dfs(adjacency, next, target, onPath);
                if (sub != -1 && (best == -1 || sub + 1 < best)) {
                    best = sub + 1;
                }
            }
        }
        onPath[node] = false;
        return best;
    }
}
