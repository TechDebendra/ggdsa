package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Word Search II (LeetCode 212) — 🔴 P0 (Hard)</h2>
 *
 * <h3>Problem</h3>
 * Given a board of letters and a list of words, return all words that can be formed on the board
 * (adjacent cells, no cell reused within a word).
 *
 * <h3>Why not run Word Search I per word?</h3>
 * That's O(W · m · n · 3^L) — the board is re-scanned for every word, repeating work for shared prefixes.
 *
 * <h3>Approach — Trie of words + a single DFS from each cell</h3>
 * <ol>
 *   <li>Insert all words into a Trie; store the full word at its terminal node.</li>
 *   <li>DFS from each cell, moving down the Trie with the board letters. If the current letter has no
 *       Trie child → prune immediately (no word has this prefix).</li>
 *   <li>When a node holding a word is reached, record it and <b>null out</b> the word (avoid duplicates).</li>
 *   <li>Backtrack by restoring the cell.</li>
 * </ol>
 *
 * <h3>Extra optimization</h3>
 * After exploring a child, if it has become a leaf with no word, remove it from its parent. This shrinks
 * the Trie as words are found, which matters greatly on large boards.
 *
 * <h3>Complexity</h3>
 * Time O(m · n · 4 · 3^(L−1)) worst case, with heavy practical pruning. Space O(total word characters).
 */
public class _77WordSearchII {

    private static class Node {
        final Node[] children = new Node[26];
        String word;
    }

    public static List<String> findWords(char[][] board, String[] words) {
        Node root = new Node();
        for (String w : words) {
            Node node = root;
            for (char ch : w.toCharArray()) {
                int i = ch - 'a';
                if (node.children[i] == null) node.children[i] = new Node();
                node = node.children[i];
            }
            node.word = w;
        }

        List<String> result = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfs(board, r, c, root, result);
            }
        }
        result.sort(null);
        return result;
    }

    private static void dfs(char[][] b, int r, int c, Node parent, List<String> result) {
        if (r < 0 || c < 0 || r >= b.length || c >= b[0].length) return;
        char ch = b[r][c];
        if (ch == '#') return;
        Node node = parent.children[ch - 'a'];
        if (node == null) return;

        if (node.word != null) {
            result.add(node.word);
            node.word = null;
        }

        b[r][c] = '#';
        dfs(b, r + 1, c, node, result);
        dfs(b, r - 1, c, node, result);
        dfs(b, r, c + 1, node, result);
        dfs(b, r, c - 1, node, result);
        b[r][c] = ch;

        if (node.word == null && isLeaf(node)) parent.children[ch - 'a'] = null;
    }

    private static boolean isLeaf(Node node) {
        for (Node child : node.children) if (child != null) return false;
        return true;
    }

    public static void main(String[] args) {
        char[][] board = {
                {'o', 'a', 'a', 'n'},
                {'e', 't', 'a', 'e'},
                {'i', 'h', 'k', 'r'},
                {'i', 'f', 'l', 'v'}};
        Check.eq("classic", List.of("eat", "oath"), findWords(board, new String[]{"oath", "pea", "eat", "rain"}));
        Check.eq("none", List.of(), findWords(new char[][]{{'a', 'b'}, {'c', 'd'}}, new String[]{"abcb"}));
        Check.eq("duplicate occurrences reported once", List.of("a"),
                findWords(new char[][]{{'a', 'a'}}, new String[]{"a"}));
    }
}
