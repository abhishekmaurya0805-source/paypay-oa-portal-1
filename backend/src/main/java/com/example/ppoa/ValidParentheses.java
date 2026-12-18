package com.example.ppoa;

import java.util.ArrayDeque;
import java.util.Deque;

/** PP-019: are the brackets ()[]{} in a string balanced and correctly nested. */
public final class ValidParentheses {
    private ValidParentheses() {}

    /** Stack of opening brackets; each closing bracket must match the most recent opener. O(n). */
    public static boolean solve(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false; // closer with nothing open
                }
                char open = stack.pop();
                if (!matches(open, c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty(); // leftovers mean unclosed brackets
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '[' && close == ']')
                || (open == '{' && close == '}');
    }

    /** Repeatedly delete adjacent "()", "[]", "{}" pairs. O(n^2). */
    public static boolean bruteForce(String s) {
        String current = s;
        String previous;
        do {
            previous = current;
            current = current.replace("()", "").replace("[]", "").replace("{}", "");
        } while (!current.equals(previous));
        return current.isEmpty();
    }
}
