package com.example.ppoa;

/** PP-042: range-sum queries with point updates, both in O(log n). */
public final class SegmentTree {
    private final int size;
    // tree[size + i] holds nums[i]; tree[k] = tree[2k] + tree[2k + 1] for inner nodes.
    private final long[] tree;

    public SegmentTree(int[] nums) {
        size = nums.length;
        tree = new long[2 * size];
        for (int i = 0; i < size; i++) {
            tree[size + i] = nums[i];
        }
        for (int k = size - 1; k >= 1; k--) {
            tree[k] = tree[2 * k] + tree[2 * k + 1];
        }
    }

    /** Sets nums[index] = value. */
    public void update(int index, int value) {
        checkIndex(index);
        int k = size + index;
        tree[k] = value;
        // Walk up to the root, recomputing each parent.
        for (k /= 2; k >= 1; k /= 2) {
            tree[k] = tree[2 * k] + tree[2 * k + 1];
        }
    }

    /** Sum of nums[left..right], both inclusive. */
    public long sumRange(int left, int right) {
        checkIndex(left);
        checkIndex(right);
        if (left > right) {
            throw new IllegalArgumentException("left > right");
        }
        long sum = 0;
        int l = left + size;
        int r = right + size + 1; // make the right end exclusive
        while (l < r) {
            if ((l & 1) == 1) { // l is a right child: take it and move past it
                sum += tree[l++];
            }
            if ((r & 1) == 1) { // r is exclusive; the node before it is a left-over piece
                sum += tree[--r];
            }
            l /= 2;
            r /= 2;
        }
        return sum;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index " + index);
        }
    }
}
