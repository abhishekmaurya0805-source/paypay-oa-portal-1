package com.example.ppoa;

import java.util.Arrays;

/** PP-036: total weight of a minimum spanning tree (Kruskal + union-find). */
public final class KruskalMst {
    private KruskalMst() {}

    /**
     * @param n number of nodes 0..n-1
     * @param edges undirected edges {a, b, weight}
     * @return total weight of the MST, or -1 if the graph is not connected
     */
    public static long solve(int n, int[][] edges) {
        if (n <= 1) {
            return 0;
        }
        // Step 1: look at the cheapest edges first.
        int[][] sorted = edges.clone();
        Arrays.sort(sorted, (x, y) -> Integer.compare(x[2], y[2]));

        // Step 2: union-find tells us whether two nodes are already connected.
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        long total = 0;
        int used = 0;
        for (int[] e : sorted) {
            int rootA = find(parent, e[0]);
            int rootB = find(parent, e[1]);
            if (rootA != rootB) { // joining two separate groups: no cycle, keep the edge
                parent[rootA] = rootB;
                total += e[2];
                used++;
                if (used == n - 1) {
                    break; // a tree on n nodes has exactly n-1 edges
                }
            }
        }
        return used == n - 1 ? total : -1;
    }

    /** Follows parents up to the group's representative (with path compression). */
    private static int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // shortcut to speed up later lookups
            x = parent[x];
        }
        return x;
    }
}
