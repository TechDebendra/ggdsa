package com.dsa.ds21gaps;

/**
 * <h2>Longest Common Prefix (LeetCode 14) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Return the longest common prefix among an array of strings, or "" if none.
 *
 * <h3>Example</h3>
 * <pre>["flower","flow","flight"] → "fl"</pre>
 *
 * <h3>Approach 1 — Vertical scanning (implemented)</h3>
 * Compare column by column: character i of the first string against character i of every other
 * string. Stop at the first mismatch or when any string ends.
 * Time O(S) where S = total characters, space O(1).
 *
 * <h3>Approach 2 — Sort, then compare first and last</h3>
 * After lexicographic sort, the common prefix of the whole array equals the common prefix of the
 * first and last strings. Time O(n log n · m).
 *
 * <h3>Approach 3 — Trie</h3>
 * Insert all words; walk from root while node has exactly one child and is not end-of-word.
 * Useful when many LCP queries are asked (see {@link _75Trie}).
 *
 * <h3>Approach 4 — Binary search on prefix length</h3>
 * O(S · log m).
 */
public class _19LongestCommonPrefix {

    public static String longestCommonPrefix(String[] words) {
        if (words.length == 0) return "";
        String first = words[0];
        for (int i = 0; i < first.length(); i++) {
            char c = first.charAt(i);
            for (int w = 1; w < words.length; w++) {
                if (i == words[w].length() || words[w].charAt(i) != c) {
                    return first.substring(0, i);
                }
            }
        }
        return first;
    }

    public static void main(String[] args) {
        Check.eq("fl", "fl", longestCommonPrefix(new String[]{"flower", "flow", "flight"}));
        Check.eq("none", "", longestCommonPrefix(new String[]{"dog", "racecar", "car"}));
        Check.eq("single", "abc", longestCommonPrefix(new String[]{"abc"}));
        Check.eq("prefix is whole word", "ab", longestCommonPrefix(new String[]{"abc", "ab"}));
    }
}
