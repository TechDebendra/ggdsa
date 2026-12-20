package com.dsa.ds21gaps;

/**
 * <h2>Longest Repeating Character Replacement (LeetCode 424) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Given an uppercase string {@code s} and integer {@code k}, you may replace at most k characters.
 * Return the length of the longest substring containing a single repeated letter after replacements.
 *
 * <h3>Example</h3>
 * <pre>s = "AABABBA", k = 1 → 4 ("AABA" → "AAAA" or "ABBB" → "BBBB")</pre>
 *
 * <h3>Intuition — Sliding Window</h3>
 * A window is valid if {@code windowLength − maxFreqInWindow ≤ k}: we keep the most frequent letter
 * and replace the rest.
 *
 * <h3>Subtle trick — maxFreq never decreases</h3>
 * When shrinking we don't recompute maxFreq. A stale (too large) maxFreq can only keep the window
 * size unchanged, never produce a wrong larger answer, because the answer only grows when a
 * genuinely larger maxFreq is found. Hence the window slides at constant size instead of shrinking,
 * giving O(n).
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(26).
 */
public class _18LongestRepeatingCharacterReplacement {

    public static int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int left = 0, maxFreq = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            maxFreq = Math.max(maxFreq, ++count[s.charAt(right) - 'A']);
            while (right - left + 1 - maxFreq > k) {
                count[s.charAt(left++) - 'A']--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        Check.eq("ABAB k=2", 4, characterReplacement("ABAB", 2));
        Check.eq("AABABBA k=1", 4, characterReplacement("AABABBA", 1));
        Check.eq("k=0", 2, characterReplacement("ABBA", 0));
    }
}
