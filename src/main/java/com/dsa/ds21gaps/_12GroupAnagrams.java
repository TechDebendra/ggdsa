package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <h2>Group Anagrams (LeetCode 49) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given an array of strings, group the anagrams together (any order).
 *
 * <h3>Example</h3>
 * <pre>["eat","tea","tan","ate","nat","bat"] → [["eat","tea","ate"],["tan","nat"],["bat"]]</pre>
 *
 * <h3>Intuition</h3>
 * Anagrams share a <b>canonical key</b>. Use a HashMap from key → list of words.
 *
 * <h3>Key choices</h3>
 * <ul>
 *   <li><b>Sorted string</b> ("eat" → "aet"): O(k log k) per word. Simple.</li>
 *   <li><b>Character count signature</b> ("#1#0#0...#1..."): O(k) per word, for lowercase a–z.
 *       Better when strings are long.</li>
 * </ul>
 *
 * <h3>Complexity</h3>
 * n words, max length k.
 * <ul>
 *   <li>Sorted key: Time O(n · k log k), space O(n · k).</li>
 *   <li>Count key:  Time O(n · k), space O(n · k).</li>
 * </ul>
 *
 * <h3>Follow-ups</h3>
 * Unicode input → use {@code Map<Character,Integer>} sorted or sorted code points as key.
 */
public class _12GroupAnagrams {

    public static List<List<String>> groupBySortedKey(String[] words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String w : words) {
            char[] chars = w.toCharArray();
            Arrays.sort(chars);
            groups.computeIfAbsent(new String(chars), k -> new ArrayList<>()).add(w);
        }
        return new ArrayList<>(groups.values());
    }

    public static List<List<String>> groupByCountKey(String[] words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String w : words) {
            int[] count = new int[26];
            for (char c : w.toCharArray()) count[c - 'a']++;
            StringBuilder key = new StringBuilder();
            for (int c : count) key.append('#').append(c);
            groups.computeIfAbsent(key.toString(), k -> new ArrayList<>()).add(w);
        }
        return new ArrayList<>(groups.values());
    }

    /** Normalizes output (sort inside groups, then sort groups) so results can be compared. */
    private static List<List<String>> normalize(List<List<String>> groups) {
        List<List<String>> out = new ArrayList<>();
        for (List<String> g : groups) {
            List<String> copy = new ArrayList<>(g);
            copy.sort(null);
            out.add(copy);
        }
        out.sort((a, b) -> a.get(0).compareTo(b.get(0)));
        return out;
    }

    public static void main(String[] args) {
        String[] in = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> expected = List.of(List.of("ate", "eat", "tea"), List.of("bat"), List.of("nat", "tan"));
        Check.eq("sorted key", expected, normalize(groupBySortedKey(in)));
        Check.eq("count key", expected, normalize(groupByCountKey(in)));
        Check.eq("empty string", List.of(List.of("")), normalize(groupByCountKey(new String[]{""})));
    }
}
