package com.dsa.ds21gaps;

/**
 * <h2>Decode Ways (LeetCode 91) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Letters are encoded 'A' → "1" … 'Z' → "26". Count the ways to decode a digit string.
 * <pre>"12" → 2 (AB, L)     "226" → 3 (BZ, VF, BBF)     "06" → 0</pre>
 *
 * <h3>DP — like Climbing Stairs with validity conditions</h3>
 * {@code dp[i]} = ways to decode prefix of length i. dp[0] = 1.
 * <ul>
 *   <li>Single digit: if {@code s[i−1] != '0'} then {@code dp[i] += dp[i−1]}.</li>
 *   <li>Two digits: if {@code 10 ≤ s[i−2..i−1] ≤ 26} then {@code dp[i] += dp[i−2]}.</li>
 * </ul>
 * Only the last two values are needed → O(1) space.
 *
 * <h3>Tricky cases (interviewers probe these)</h3>
 * <ul>
 *   <li>Leading zero "0…" → 0.</li>
 *   <li>"10", "20" → '0' must pair with the preceding 1/2.</li>
 *   <li>"30", "100" → 0 (no valid pairing for '0').</li>
 *   <li>"27" → only 1 way (27 &gt; 26).</li>
 * </ul>
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(1).
 *
 * <h3>Follow-up</h3>
 * Decode Ways II (LC 639) with '*' wildcard — same DP with counting multipliers, mod 1e9+7.
 */
public class _63DecodeWays {

    public static int numDecodings(String s) {
        if (s.isEmpty() || s.charAt(0) == '0') return 0;
        int prev2 = 1, prev1 = 1;
        for (int i = 2; i <= s.length(); i++) {
            int cur = 0;
            if (s.charAt(i - 1) != '0') cur += prev1;
            int two = (s.charAt(i - 2) - '0') * 10 + (s.charAt(i - 1) - '0');
            if (two >= 10 && two <= 26) cur += prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        Check.eq("12", 2, numDecodings("12"));
        Check.eq("226", 3, numDecodings("226"));
        Check.eq("06", 0, numDecodings("06"));
        Check.eq("10", 1, numDecodings("10"));
        Check.eq("100", 0, numDecodings("100"));
        Check.eq("27", 1, numDecodings("27"));
        Check.eq("11106", 2, numDecodings("11106"));
    }
}
