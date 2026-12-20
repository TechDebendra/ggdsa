package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Trie / Prefix Tree (LeetCode 208) + Autocomplete — 🔴 P0</h2>
 *
 * <h3>What is a Trie?</h3>
 * A tree where each edge is a character and each root-to-node path spells a prefix. A flag marks
 * nodes where a complete word ends. Lookups cost O(L) (word length), <b>independent of how many words</b>
 * are stored.
 *
 * <h3>Node representation</h3>
 * <ul>
 *   <li>{@code TrieNode[26]} array — fastest, fixed alphabet (implemented).</li>
 *   <li>{@code HashMap<Character, TrieNode>} — sparse/Unicode alphabets, less memory per node.</li>
 * </ul>
 *
 * <h3>Operations</h3>
 * <ul>
 *   <li>{@code insert(word)}: walk/create nodes; mark the last node {@code isEnd}. O(L).</li>
 *   <li>{@code search(word)}: walk; true only if the path exists <b>and</b> isEnd. O(L).</li>
 *   <li>{@code startsWith(prefix)}: walk; true if the path exists. O(L).</li>
 *   <li>{@code autocomplete(prefix, k)}: walk to the prefix node, then DFS in alphabetical order
 *       collecting up to k words.</li>
 * </ul>
 *
 * <h3>Trie vs HashSet</h3>
 * HashSet: O(L) exact lookup but no prefix queries. Trie: prefix queries, sorted iteration, shared
 * prefixes save memory for similar keys; but node overhead can be large.
 *
 * <h3>Real-world uses</h3>
 * Search-box typeahead, IP routing (longest prefix match), spell-checkers, T9.
 * In production, typeahead usually stores the top-k suggestions per node to avoid DFS per keystroke.
 *
 * <h3>Complexity</h3>
 * Space O(total characters · 26) worst case.
 */
public class _75Trie {

    static class TrieNode {
        final TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }

    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            int i = ch - 'a';
            if (node.children[i] == null) node.children[i] = new TrieNode();
            node = node.children[i];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode node = walk(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return walk(prefix) != null;
    }

    public List<String> autocomplete(String prefix, int k) {
        List<String> result = new ArrayList<>();
        TrieNode node = walk(prefix);
        if (node != null) collect(node, new StringBuilder(prefix), result, k);
        return result;
    }

    private void collect(TrieNode node, StringBuilder sb, List<String> out, int k) {
        if (out.size() == k) return;
        if (node.isEnd) out.add(sb.toString());
        for (int i = 0; i < 26 && out.size() < k; i++) {
            if (node.children[i] == null) continue;
            sb.append((char) ('a' + i));
            collect(node.children[i], sb, out, k);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    private TrieNode walk(String s) {
        TrieNode node = root;
        for (char ch : s.toCharArray()) {
            node = node.children[ch - 'a'];
            if (node == null) return null;
        }
        return node;
    }

    public static void main(String[] args) {
        _75Trie trie = new _75Trie();
        trie.insert("apple");
        Check.eq("search apple", true, trie.search("apple"));
        Check.eq("search app (prefix only)", false, trie.search("app"));
        Check.eq("startsWith app", true, trie.startsWith("app"));
        trie.insert("app");
        Check.eq("search app after insert", true, trie.search("app"));

        for (String w : new String[]{"apply", "apt", "bat", "application"}) trie.insert(w);
        Check.eq("autocomplete ap, 3", List.of("app", "apple", "application"), trie.autocomplete("ap", 3));
        Check.eq("autocomplete none", List.of(), trie.autocomplete("z", 5));
    }
}
