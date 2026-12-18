package com.example.ppoa;

import java.util.ArrayDeque;
import java.util.Deque;

/** Arcade Intro: reverse the text inside each pair of parentheses, innermost first. */
public final class ArcadeReverseInParentheses {
    private ArcadeReverseInParentheses() {}

    public static String reverseInParentheses(String inputString) {
        // each stack entry is the text built before the matching '(' was seen
        Deque<StringBuilder> stack = new ArrayDeque<>();
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < inputString.length(); i++) {
            char c = inputString.charAt(i);
            if (c == '(') {
                stack.push(current); // save what we have, start a fresh group
                current = new StringBuilder();
            } else if (c == ')') {
                current.reverse(); // group finished: reverse it
                StringBuilder outer = stack.pop();
                outer.append(current); // glue back onto the outer text
                current = outer;
            } else {
                current.append(c);
            }
        }
        return current.toString();
    }
}
