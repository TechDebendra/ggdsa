package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>KMP Pattern Searching (Knuth–Morris–Pratt) — LeetCode 28 — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Find all occurrences of {@code pattern} (length m) in {@code text} (length n) in O(n + m).
 *
 * <h3>Why not naive?</h3>
 * Naive search (ds9string._07) is O(n·m): after a mismatch it restarts from the next text index
 * and re-compares characters it already matched.
 *
 * <h3>Key idea — LPS array (Longest Proper Prefix which is also Suffix)</h3>
 * {@code lps[i]} = length of the longest proper prefix of {@code pattern[0..i]} that is also a suffix of it.
 * On a mismatch after matching j characters, we know the last {@code lps[j-1]} characters of the
 * text already match the pattern's prefix — so we continue from {@code j = lps[j-1]} without moving
 * back in the text. The text pointer <b>never moves backwards</b>.
 *
 * <h3>LPS example</h3>
 * <pre>
 * pattern: a a b a a a b
 * lps    : 0 1 0 1 2 2 3
 * </pre>
 *
 * <h3>Building LPS (O(m))</h3>
 * {@code len} = length of the current matched prefix. If {@code p[i] == p[len]}: lps[i] = ++len.
 * Else if len &gt; 0: fall back {@code len = lps[len-1]} (don't increment i). Else lps[i] = 0.
 *
 * <h3>Complexity</h3>
 * Time O(n + m), space O(m).
 *
 * <h3>Related</h3>
 * <ul>
 *   <li>Rabin–Karp (ds9string._08): rolling hash, average O(n+m), worst O(n·m).</li>
 *   <li>Z-algorithm: also O(n+m).</li>
 *   <li>LPS array alone solves: Shortest Palindrome (LC 214), Repeated Substring Pattern (LC 459).</li>
 * </ul>
 */
public class _15KMPPatternSearch {

    public static int[] buildLps(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0, i = 1;
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }

    public static List<Integer> search(String text, String pattern) {
        List<Integer> result = new ArrayList<>();
        if (pattern.isEmpty()) return result;
        int[] lps = buildLps(pattern);
        int i = 0, j = 0;
        while (i < text.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
                if (j == pattern.length()) {
                    result.add(i - j);
                    j = lps[j - 1];
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return result;
    }

    /** LeetCode 28: index of first occurrence, or -1. */
    public static int strStr(String haystack, String needle) {
        if (needle.isEmpty()) return 0;
        List<Integer> all = search(haystack, needle);
        return all.isEmpty() ? -1 : all.get(0);
    }

    public static void main(String[] args) {
        Check.eq("lps", new int[]{0, 1, 0, 1, 2, 2, 3}, buildLps("aabaaab"));
        Check.eq("lps 2", new int[]{0, 0, 1, 0, 0}, buildLps("abacd"));
        Check.eq("overlapping matches", List.of(0, 1, 2, 3, 4), search("aaaaaa", "aa"));
        Check.eq("search", List.of(10), search("ABABDABACDABABCABAB", "ABABCABAB"));
        Check.eq("strStr", 0, strStr("sadbutsad", "sad"));
        Check.eq("strStr none", -1, strStr("leetcode", "leeto"));
    }
}
