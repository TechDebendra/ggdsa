package com.dsa.ds21gaps;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/**
 * <h2>Word Ladder (LeetCode 127) — 🔴 P0 (Hard)</h2>
 *
 * <h3>Problem</h3>
 * Transform {@code beginWord} into {@code endWord} by changing one letter at a time; each intermediate
 * word must be in {@code wordList}. Return the number of words in the shortest sequence (0 if impossible).
 *
 * <h3>Example</h3>
 * <pre>hit → hot → dot → dog → cog   ⇒ 5</pre>
 *
 * <h3>Modelling</h3>
 * Implicit unweighted graph: words are vertices; an edge joins words differing in exactly one letter.
 * Shortest path in an unweighted graph ⇒ <b>BFS</b>.
 *
 * <h3>Neighbour generation</h3>
 * For each position (L) try all 26 letters and check membership in a HashSet → O(26 · L) candidates
 * per word, each O(L) to build/hash. Removing a word from the set when it is enqueued acts as
 * "visited" and prevents revisits.
 *
 * <h3>Complexity</h3>
 * Time O(N · L² · 26), space O(N · L).
 *
 * <h3>Optimizations to mention</h3>
 * <ul>
 *   <li><b>Bidirectional BFS</b> (implemented): expand the smaller frontier from both ends;
 *       explores ~2·b^(d/2) instead of b^d nodes.</li>
 *   <li>Pattern buckets ("h*t" → [hot, hit]) to precompute adjacency.</li>
 *   <li>Word Ladder II (LC 126): BFS to build a parent DAG, then DFS for all shortest paths.</li>
 * </ul>
 */
public class _44WordLadder {

    public static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;

        Queue<String> queue = new ArrayDeque<>();
        queue.offer(beginWord);
        dict.remove(beginWord);
        int steps = 1;
        while (!queue.isEmpty()) {
            for (int size = queue.size(); size > 0; size--) {
                char[] word = queue.poll().toCharArray();
                for (int i = 0; i < word.length; i++) {
                    char original = word[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        word[i] = c;
                        String next = new String(word);
                        if (next.equals(endWord)) return steps + 1;
                        if (dict.remove(next)) queue.offer(next);
                    }
                    word[i] = original;
                }
            }
            steps++;
        }
        return 0;
    }

    public static int ladderLengthBidirectional(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        Set<String> front = new HashSet<>(Set.of(beginWord));
        Set<String> back = new HashSet<>(Set.of(endWord));
        dict.remove(endWord);
        int steps = 1;
        while (!front.isEmpty() && !back.isEmpty()) {
            if (front.size() > back.size()) {
                Set<String> t = front;
                front = back;
                back = t;
            }
            Set<String> next = new HashSet<>();
            for (String w : front) {
                char[] chars = w.toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    char original = chars[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        chars[i] = c;
                        String cand = new String(chars);
                        if (back.contains(cand)) return steps + 1;
                        if (dict.remove(cand)) next.add(cand);
                    }
                    chars[i] = original;
                }
            }
            front = next;
            steps++;
        }
        return 0;
    }

    public static void main(String[] args) {
        List<String> words = List.of("hot", "dot", "dog", "lot", "log", "cog");
        Check.eq("bfs", 5, ladderLength("hit", "cog", words));
        Check.eq("bidirectional", 5, ladderLengthBidirectional("hit", "cog", words));
        Check.eq("end missing", 0, ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log")));
        Check.eq("one step", 2, ladderLengthBidirectional("a", "c", List.of("a", "b", "c")));
    }
}
