package com.example.ppoa;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

/** PP-020: implement a FIFO queue using only stacks. */
public final class QueueUsingStacks {
    private QueueUsingStacks() {}

    /** Two stacks: push onto "in"; when "out" is empty, pour "in" into "out" (reverses the order). */
    public static final class MyQueue {
        private final Deque<Integer> in = new ArrayDeque<>();
        private final Deque<Integer> out = new ArrayDeque<>();

        public void push(int value) {
            in.push(value);
        }

        public int pop() {
            moveIfNeeded();
            return out.pop();
        }

        public int peek() {
            moveIfNeeded();
            return out.peek();
        }

        public boolean isEmpty() {
            return in.isEmpty() && out.isEmpty();
        }

        private void moveIfNeeded() {
            if (isEmpty()) {
                throw new NoSuchElementException("queue is empty");
            }
            if (out.isEmpty()) {
                while (!in.isEmpty()) {
                    out.push(in.pop());
                }
            }
        }
    }
}
