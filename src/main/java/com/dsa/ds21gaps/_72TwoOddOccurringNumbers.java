package com.dsa.ds21gaps;

import java.util.Arrays;

/**
 * <h2>Two Odd-Occurring Numbers / Single Number III (LeetCode 260) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Exactly two elements appear once (odd times); all others appear twice (even times). Find both in
 * O(n) time and O(1) space.
 * <pre>[1,2,1,3,2,5] → [3,5]</pre>
 *
 * <h3>Algorithm</h3>
 * <ol>
 *   <li>XOR everything → {@code xor = a ^ b} (pairs cancel). Since a ≠ b, xor ≠ 0.</li>
 *   <li>Pick any set bit of xor — a and b <b>differ</b> at that bit. Use the lowest:
 *       {@code diff = xor & −xor}.</li>
 *   <li>Partition all numbers by that bit. Each group contains exactly one of a/b plus complete pairs.
 *       XOR each group → a and b.</li>
 * </ol>
 *
 * <h3>Edge case</h3>
 * {@code xor & −xor} works even when xor == Integer.MIN_VALUE (−MIN overflows to MIN, which is still
 * the correct lowest-bit mask).
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(1).
 */
public class _72TwoOddOccurringNumbers {

    public static int[] singleNumberIII(int[] nums) {
        int xor = 0;
        for (int n : nums) xor ^= n;
        int diff = xor & -xor;
        int a = 0, b = 0;
        for (int n : nums) {
            if ((n & diff) == 0) a ^= n;
            else b ^= n;
        }
        int[] result = {a, b};
        Arrays.sort(result);
        return result;
    }

    public static void main(String[] args) {
        Check.eq("classic", new int[]{3, 5}, singleNumberIII(new int[]{1, 2, 1, 3, 2, 5}));
        Check.eq("negatives", new int[]{-1, 0}, singleNumberIII(new int[]{-1, 0}));
        Check.eq("odd counts", new int[]{4, 7}, singleNumberIII(new int[]{4, 4, 4, 7, 9, 9}));
        Check.eq("min value", new int[]{Integer.MIN_VALUE, 0}, singleNumberIII(new int[]{Integer.MIN_VALUE, 0, 8, 8}));
    }
}
