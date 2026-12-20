package com.dsa.ds21gaps;

/**
 * <h2>Longest Palindromic Substring (LeetCode 5) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Return the longest <b>contiguous</b> palindromic substring of {@code s}.
 *
 * <h3>Example</h3>
 * <pre>"babad" → "bab" (or "aba"),  "cbbd" → "bb"</pre>
 *
 * <h3>Approach 1 — Expand Around Center (implemented, preferred in interviews)</h3>
 * Every palindrome mirrors around its center. There are {@code 2n − 1} centers:
 * n single characters (odd length) and n − 1 gaps between characters (even length).
 * Expand outward while characters match and keep the longest.
 * Time O(n²), space O(1).
 *
 * <h3>Approach 2 — DP</h3>
 * {@code dp[i][j] = s[i]==s[j] && (j − i < 3 || dp[i+1][j−1])}. Time O(n²), space O(n²).
 * Implemented as {@link #longestPalindromeDp(String)} for comparison.
 *
 * <h3>Approach 3 — Manacher's algorithm</h3>
 * O(n) time; rarely expected in interviews but good to mention.
 *
 * <h3>Don't confuse with</h3>
 * Longest Palindromic <b>Subsequence</b> (LC 516, see {@link _61LongestPalindromicSubsequence})
 * — characters need not be contiguous; solved with LCS(s, reverse(s)) or interval DP.
 *
 * <h3>Follow-up</h3>
 * Count all palindromic substrings (LC 647) — same expand-around-center, count instead of max.
 */
public class _17LongestPalindromicSubstring {

    public static String longestPalindrome(String s) {
        if (s.length() < 2) return s;
        int start = 0, maxLen = 1;
        for (int center = 0; center < s.length(); center++) {
            int odd = expand(s, center, center);
            int even = expand(s, center, center + 1);
            int len = Math.max(odd, even);
            if (len > maxLen) {
                maxLen = len;
                start = center - (len - 1) / 2;
            }
        }
        return s.substring(start, start + maxLen);
    }

    private static int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    public static String longestPalindromeDp(String s) {
        int n = s.length();
        if (n < 2) return s;
        boolean[][] dp = new boolean[n][n];
        int start = 0, maxLen = 1;
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i < 3 || dp[i + 1][j - 1])) {
                    dp[i][j] = true;
                    if (j - i + 1 > maxLen) {
                        maxLen = j - i + 1;
                        start = i;
                    }
                }
            }
        }
        return s.substring(start, start + maxLen);
    }

    /** LeetCode 647: number of palindromic substrings. */
    public static int countPalindromicSubstrings(String s) {
        int count = 0;
        for (int c = 0; c < s.length(); c++) {
            count += countFrom(s, c, c) + countFrom(s, c, c + 1);
        }
        return count;
    }

    private static int countFrom(String s, int l, int r) {
        int count = 0;
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            count++;
            l--;
            r++;
        }
        return count;
    }

    public static void main(String[] args) {
        Check.eq("babad", "bab", longestPalindrome("babad"));
        Check.eq("cbbd (even)", "bb", longestPalindrome("cbbd"));
        Check.eq("whole string", "racecar", longestPalindrome("racecar"));
        Check.eq("dp agrees", "anana", longestPalindromeDp("bananas"));
        Check.eq("count aaa", 6, countPalindromicSubstrings("aaa"));
    }
}
