package com.dsa.ds21gaps;

/**
 * <h2>Longest Palindromic Subsequence (LeetCode 516) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Length of the longest subsequence (not necessarily contiguous) of s that is a palindrome.
 * <pre>"bbbab" → 4 ("bbbb")     "cbbd" → 2 ("bb")</pre>
 *
 * <h3>Approach 1 — Interval DP (implemented)</h3>
 * {@code dp[i][j]} = LPS length within s[i..j].
 * <pre>
 * s[i] == s[j] → dp[i][j] = dp[i+1][j−1] + 2
 * otherwise    → dp[i][j] = max(dp[i+1][j], dp[i][j−1])
 * dp[i][i] = 1
 * </pre>
 * Fill i from n−1 down to 0 (row i depends on row i+1). Space-optimized to two 1-D arrays.
 *
 * <h3>Approach 2 — Reduction to LCS</h3>
 * LPS(s) = LCS(s, reverse(s)). Reuses the LCS code already in ds20dynamicprograming.
 *
 * <h3>Complexity</h3>
 * Time O(n²), space O(n²) → O(n).
 *
 * <h3>Related</h3>
 * <ul>
 *   <li>Minimum insertions to make a palindrome (LC 1312) = n − LPS.</li>
 *   <li>Minimum deletions to make a palindrome = n − LPS.</li>
 *   <li>Longest Palindromic <b>Substring</b> ({@link _17LongestPalindromicSubstring}) — contiguous.</li>
 * </ul>
 */
public class _61LongestPalindromicSubsequence {

    public static int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[] next = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            int[] cur = new int[n];
            cur[i] = 1;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    cur[j] = next[j - 1] + 2;
                } else {
                    cur[j] = Math.max(next[j], cur[j - 1]);
                }
            }
            next = cur;
        }
        return n == 0 ? 0 : next[n - 1];
    }

    public static int minInsertionsToPalindrome(String s) {
        return s.length() - longestPalindromeSubseq(s);
    }

    public static void main(String[] args) {
        Check.eq("bbbab", 4, longestPalindromeSubseq("bbbab"));
        Check.eq("cbbd", 2, longestPalindromeSubseq("cbbd"));
        Check.eq("single", 1, longestPalindromeSubseq("a"));
        Check.eq("min insertions mbadm", 2, minInsertionsToPalindrome("mbadm"));
        Check.eq("min insertions leetcode", 5, minInsertionsToPalindrome("leetcode"));
    }
}
