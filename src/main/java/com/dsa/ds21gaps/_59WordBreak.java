package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * <h2>Word Break (LeetCode 139) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Can string {@code s} be segmented into a space-separated sequence of dictionary words
 * (words may be reused)?
 * <pre>s = "leetcode", dict = ["leet","code"] → true
 * s = "catsandog", dict = ["cats","dog","sand","and","cat"] → false</pre>
 *
 * <h3>DP</h3>
 * {@code dp[i]} = prefix {@code s[0..i)} can be segmented. dp[0] = true (empty string).
 * <pre>dp[i] = OR over j &lt; i of ( dp[j] AND s[j..i) ∈ dict )</pre>
 * Optimization: only try j with {@code i − j ≤ maxWordLength}.
 *
 * <h3>Complexity</h3>
 * Time O(n · L · L) with L = max word length (substring + hashing cost), space O(n).
 *
 * <h3>Alternatives</h3>
 * <ul>
 *   <li>BFS over start indices (each index is a node; edge j → i when s[j..i) is a word).</li>
 *   <li>Trie over the dictionary to scan forward from each j without substring creation.</li>
 * </ul>
 *
 * <h3>Follow-up — Word Break II (LC 140): return all sentences</h3>
 * Backtracking with memoization (map start index → list of sentences). Output can be exponential.
 * Implemented in {@link #wordBreakAll(String, List)}.
 */
public class _59WordBreak {

    public static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int maxLen = 0;
        for (String w : wordDict) maxLen = Math.max(maxLen, w.length());

        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = Math.max(0, i - maxLen); j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }

    public static List<String> wordBreakAll(String s, List<String> wordDict) {
        return solve(s, 0, new HashSet<>(wordDict), new java.util.HashMap<>());
    }

    private static List<String> solve(String s, int start, Set<String> dict, java.util.Map<Integer, List<String>> memo) {
        if (memo.containsKey(start)) return memo.get(start);
        List<String> result = new ArrayList<>();
        if (start == s.length()) {
            result.add("");
        } else {
            for (int end = start + 1; end <= s.length(); end++) {
                String word = s.substring(start, end);
                if (!dict.contains(word)) continue;
                for (String rest : solve(s, end, dict, memo)) {
                    result.add(rest.isEmpty() ? word : word + " " + rest);
                }
            }
        }
        memo.put(start, result);
        return result;
    }

    public static void main(String[] args) {
        Check.eq("leetcode", true, wordBreak("leetcode", List.of("leet", "code")));
        Check.eq("reuse", true, wordBreak("applepenapple", List.of("apple", "pen")));
        Check.eq("catsandog", false, wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat")));
        List<String> all = wordBreakAll("catsanddog", List.of("cat", "cats", "and", "sand", "dog"));
        all.sort(null);
        Check.eq("word break II", List.of("cat sand dog", "cats and dog"), all);
    }
}
