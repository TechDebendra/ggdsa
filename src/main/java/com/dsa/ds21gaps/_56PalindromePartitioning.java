package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Palindrome Partitioning (LeetCode 131) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Partition {@code s} so that every substring is a palindrome; return all such partitions.
 * <pre>"aab" → [["a","a","b"], ["aa","b"]]</pre>
 *
 * <h3>Approach — backtracking over cut positions</h3>
 * At index {@code start}, try every end {@code end ≥ start}; if {@code s[start..end]} is a palindrome,
 * choose it and recurse from {@code end + 1}. Record when start == n.
 *
 * <h3>Optimization — precompute palindrome table</h3>
 * {@code isPal[i][j] = s[i]==s[j] && (j − i < 2 || isPal[i+1][j−1])} in O(n²), making every check O(1)
 * instead of O(n).
 *
 * <h3>Complexity</h3>
 * Time O(n · 2^n) worst case ("aaaa…": every one of the 2^(n−1) cut patterns is valid). Space O(n²) table.
 *
 * <h3>Follow-up — Palindrome Partitioning II (LC 132): minimum cuts</h3>
 * DP: {@code cuts[i]} = min cuts for prefix s[0..i]. If s[0..i] is a palindrome → 0; else
 * {@code min(cuts[j−1] + 1)} over j with s[j..i] palindrome. O(n²). Implemented in {@link #minCut(String)}.
 */
public class _56PalindromePartitioning {

    public static List<List<String>> partition(String s) {
        boolean[][] isPal = palindromeTable(s);
        List<List<String>> result = new ArrayList<>();
        backtrack(s, 0, isPal, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(String s, int start, boolean[][] isPal, List<String> path, List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (!isPal[start][end]) continue;
            path.add(s.substring(start, end + 1));
            backtrack(s, end + 1, isPal, path, result);
            path.remove(path.size() - 1);
        }
    }

    private static boolean[][] palindromeTable(String s) {
        int n = s.length();
        boolean[][] isPal = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                isPal[i][j] = s.charAt(i) == s.charAt(j) && (j - i < 2 || isPal[i + 1][j - 1]);
            }
        }
        return isPal;
    }

    public static int minCut(String s) {
        int n = s.length();
        boolean[][] isPal = palindromeTable(s);
        int[] cuts = new int[n];
        for (int i = 0; i < n; i++) {
            if (isPal[0][i]) {
                cuts[i] = 0;
                continue;
            }
            cuts[i] = i;
            for (int j = 1; j <= i; j++) {
                if (isPal[j][i]) cuts[i] = Math.min(cuts[i], cuts[j - 1] + 1);
            }
        }
        return n == 0 ? 0 : cuts[n - 1];
    }

    public static void main(String[] args) {
        Check.eq("aab", List.of(List.of("a", "a", "b"), List.of("aa", "b")), partition("aab"));
        Check.eq("single", List.of(List.of("a")), partition("a"));
        Check.eq("aaaa count = 2^3", 8, partition("aaaa").size());
        Check.eq("min cut aab", 1, minCut("aab"));
        Check.eq("min cut palindrome", 0, minCut("racecar"));
        Check.eq("min cut abc", 2, minCut("abc"));
    }
}
