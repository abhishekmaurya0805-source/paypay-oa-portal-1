package com.example.ppoa;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/** PP-009: level-order traversal of a binary tree. */
public final class LevelOrder {
    public record TreeNode(int val, TreeNode left, TreeNode right) {
        public static TreeNode leaf(int val) {
            return new TreeNode(val, null, null);
        }
    }

    private LevelOrder() {}

    /** BFS by level: O(n) time, O(width) space. */
    public static List<List<Integer>> solve(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val());
                if (node.left() != null) {
                    queue.add(node.left());
                }
                if (node.right() != null) {
                    queue.add(node.right());
                }
            }
            levels.add(level);
        }
        return levels;
    }
}
