package com.example.ppoa;

import java.util.HashMap;
import java.util.Map;

/** PP-041: prefix tree supporting insert, exact search and prefix search. */
public final class Trie {
    private static final class Node {
        final Map<Character, Node> children = new HashMap<>();
        boolean isWord; // true if a word ends at this node
    }

    private final Node root = new Node();

    /** Adds a word, creating nodes for any missing letters. */
    public void insert(String word) {
        Node node = root;
        for (char c : word.toCharArray()) {
            node = node.children.computeIfAbsent(c, k -> new Node());
        }
        node.isWord = true;
    }

    /** True only if this exact word was inserted. */
    public boolean search(String word) {
        Node node = find(word);
        return node != null && node.isWord;
    }

    /** True if any inserted word starts with the prefix. */
    public boolean startsWith(String prefix) {
        return find(prefix) != null;
    }

    /** Walks down the tree following the letters; null if the path breaks. */
    private Node find(String text) {
        Node node = root;
        for (char c : text.toCharArray()) {
            node = node.children.get(c);
            if (node == null) {
                return null;
            }
        }
        return node;
    }
}
