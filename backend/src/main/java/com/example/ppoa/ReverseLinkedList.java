package com.example.ppoa;

/** PP-029: reverse a singly linked list. */
public final class ReverseLinkedList {
    private ReverseLinkedList() {}

    /** Simple singly linked list node. */
    public static final class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /** Walk once, pointing each node back at the previous one. O(n) time, O(1) space. */
    public static ListNode solve(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next; // save before we overwrite it
            current.next = previous;      // flip the arrow
            previous = current;
            current = next;
        }
        return previous; // old tail is the new head
    }

    /** Recursive version: reverse the rest, then append the head at the end. O(n) time, O(n) stack. */
    public static ListNode bruteForce(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = bruteForce(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }
}
