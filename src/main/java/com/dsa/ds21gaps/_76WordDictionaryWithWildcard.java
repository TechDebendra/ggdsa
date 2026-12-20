package com.dsa.ds21gaps;

/**
 * <h2>Design Add and Search Words Data Structure (LeetCode 211) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Support {@code addWord(word)} and {@code search(pattern)} where '.' in the pattern matches any one letter.
 * <pre>add "bad","dad","mad" → search "pad" = false, "bad" = true, ".ad" = true, "b.." = true</pre>
 *
 * <h3>Approach — Trie + DFS on wildcards</h3>
 * Normal characters follow a single child. A '.' must try <b>every</b> non-null child (branching DFS).
 *
 * <h3>Complexity</h3>
 * <ul>
 *   <li>addWord: O(L).</li>
 *   <li>search without dots: O(L).</li>
 *   <li>search worst case (all dots): O(26^L) bounded by the number of trie nodes, i.e. O(N) total nodes.</li>
 * </ul>
 *
 * <h3>Alternative</h3>
 * Bucket words by length in a HashMap and regex/compare each — simpler but O(#words · L) per search.
 */
public class _76WordDictionaryWithWildcard {

    private static class Node {
        final Node[] children = new Node[26];
        boolean isEnd;
    }

    private final Node root = new Node();

    public void addWord(String word) {
        Node node = root;
        for (char ch : word.toCharArray()) {
            int i = ch - 'a';
            if (node.children[i] == null) node.children[i] = new Node();
            node = node.children[i];
        }
        node.isEnd = true;
    }

    public boolean search(String pattern) {
        return dfs(pattern, 0, root);
    }

    private boolean dfs(String p, int index, Node node) {
        if (index == p.length()) return node.isEnd;
        char ch = p.charAt(index);
        if (ch == '.') {
            for (Node child : node.children) {
                if (child != null && dfs(p, index + 1, child)) return true;
            }
            return false;
        }
        Node next = node.children[ch - 'a'];
        return next != null && dfs(p, index + 1, next);
    }

    public static void main(String[] args) {
        _76WordDictionaryWithWildcard d = new _76WordDictionaryWithWildcard();
        d.addWord("bad");
        d.addWord("dad");
        d.addWord("mad");
        Check.eq("pad", false, d.search("pad"));
        Check.eq("bad", true, d.search("bad"));
        Check.eq(".ad", true, d.search(".ad"));
        Check.eq("b..", true, d.search("b.."));
        Check.eq("too long", false, d.search("b..."));
        Check.eq("...", true, d.search("..."));
    }
}
