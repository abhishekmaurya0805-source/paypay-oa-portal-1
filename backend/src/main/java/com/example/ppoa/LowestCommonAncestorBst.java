package com.example.ppoa;

/** PP-030: lowest common ancestor of two values in a binary search tree. */
public final class LowestCommonAncestorBst {
    private LowestCommonAncestorBst() {}

    /** Binary tree node. */
    public static final class Node {
        public final int val;
        public Node left;
        public Node right;

        public Node(int val) {
            this.val = val;
        }
    }

    /** Use the BST order: if both values are smaller go left, both bigger go right, otherwise this node splits them. O(h). */
    public static Node solve(Node root, int p, int q) {
        Node current = root;
        while (current != null) {
            if (p < current.val && q < current.val) {
                current = current.left;
            } else if (p > current.val && q > current.val) {
                current = current.right;
            } else {
                return current; // p and q are on different sides (or one equals this node)
            }
        }
        return null;
    }

    /** Ignores BST order: general-tree recursion visiting every node. O(n). */
    public static Node bruteForce(Node root, int p, int q) {
        if (root == null || root.val == p || root.val == q) {
            return root;
        }
        Node left = bruteForce(root.left, p, q);
        Node right = bruteForce(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }
}
