package com.dsa.ds21gaps;

/**
 * <h2>Minimum Window Substring (LeetCode 76) — 🔴 P0 (Hard)</h2>
 *
 * <h3>Problem</h3>
 * Given strings {@code s} and {@code t}, return the smallest substring of {@code s} that contains
 * every character of {@code t} <b>including duplicates</b>. Return "" if none exists.
 *
 * <h3>Example</h3>
 * <pre>s = "ADOBECODEBANC", t = "ABC" → "BANC"</pre>
 *
 * <h3>Variable-size Sliding Window template</h3>
 * <ol>
 *   <li>Expand {@code right}; add s[right] to the window.</li>
 *   <li>While the window is <b>valid</b> (contains all of t): record answer, then shrink from {@code left}.</li>
 * </ol>
 *
 * <h3>Validity in O(1)</h3>
 * Keep {@code need[c]} = how many more of c the window still needs (initially counts of t), and
 * {@code missing} = total characters still needed (initially |t|).
 * <ul>
 *   <li>Adding c: if {@code need[c] > 0} then {@code missing--}; then {@code need[c]--}
 *       (can go negative = surplus).</li>
 *   <li>Removing c: {@code need[c]++}; if {@code need[c] > 0} then {@code missing++}.</li>
 *   <li>Window valid ⇔ {@code missing == 0}.</li>
 * </ul>
 *
 * <h3>Complexity</h3>
 * Time O(|s| + |t|) — each index enters and leaves the window once. Space O(charset) = O(128).
 *
 * <h3>Same template solves</h3>
 * Longest Substring Without Repeating (ds9string._11), Find All Anagrams (LC 438),
 * Permutation in String (LC 567), Longest Repeating Character Replacement (_18).
 */
public class _16MinimumWindowSubstring {

    public static String minWindow(String s, String t) {
        if (t.isEmpty() || s.length() < t.length()) return "";
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;

        int missing = t.length();
        int left = 0, bestStart = 0, bestLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char in = s.charAt(right);
            if (need[in] > 0) missing--;
            need[in]--;

            while (missing == 0) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                char out = s.charAt(left++);
                need[out]++;
                if (need[out] > 0) missing++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }

    public static void main(String[] args) {
        Check.eq("classic", "BANC", minWindow("ADOBECODEBANC", "ABC"));
        Check.eq("exact", "a", minWindow("a", "a"));
        Check.eq("duplicates needed", "", minWindow("a", "aa"));
        Check.eq("dup in t", "aa", minWindow("baab", "aa"));
    }
}
