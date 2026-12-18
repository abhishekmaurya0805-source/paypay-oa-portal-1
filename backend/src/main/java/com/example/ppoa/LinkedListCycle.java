package com.example.ppoa;

import java.util.HashSet;
import java.util.Set;

/** PP-028: does a singly linked list contain a cycle. */
public final class LinkedListCycle {
    private LinkedListCycle() {}

    /** Simple singly linked list node. */
    public static final class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /** Floyd: a slow pointer (1 step) and a fast pointer (2 steps) meet if and only if there is a cycle. O(n), O(1) space. */
    public static boolean solve(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false; // fast fell off the end
    }

    /** Remember every visited node in a set. O(n) space. */
    public static boolean bruteForce(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        ListNode current = head;
        while (current != null) {
            if (!visited.add(current)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}
