package com.dsa.ds21gaps;

/**
 * <h2>Missing Number (LeetCode 268) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Array of n distinct numbers from [0, n] — exactly one is missing. Find it in O(n) time, O(1) space.
 * <pre>[3,0,1] → 2     [9,6,4,2,3,5,7,0,1] → 8</pre>
 *
 * <h3>Approach 1 — Gauss sum</h3>
 * {@code missing = n(n+1)/2 − sum(nums)}. Risk: overflow for large n (use long, or subtract as you go).
 *
 * <h3>Approach 2 — XOR (preferred, overflow-free)</h3>
 * XOR all indices 0..n and all values; every present number cancels with its index, leaving the missing one.
 * <pre>missing = n ^ (0 ^ nums[0]) ^ (1 ^ nums[1]) ^ … </pre>
 *
 * <h3>Approach 3 — Cyclic sort / index marking</h3>
 * Place each value v at index v; the first index with a wrong value is missing. Modifies input.
 *
 * <h3>Complexity</h3>
 * O(n) time, O(1) space for all three.
 *
 * <h3>Related</h3>
 * Missing and Repeating ({@link _05MissingAndRepeatingNumber}), First Missing Positive (LC 41, cyclic sort),
 * Find the Duplicate Number (LC 287, Floyd's cycle detection).
 */
public class _71MissingNumber {

    public static int missingNumberXor(int[] nums) {
        int x = nums.length;
        for (int i = 0; i < nums.length; i++) x ^= i ^ nums[i];
        return x;
    }

    public static int missingNumberSum(int[] nums) {
        long n = nums.length;
        long expected = n * (n + 1) / 2;
        long actual = 0;
        for (int v : nums) actual += v;
        return (int) (expected - actual);
    }

    public static void main(String[] args) {
        Check.eq("xor", 2, missingNumberXor(new int[]{3, 0, 1}));
        Check.eq("xor 8", 8, missingNumberXor(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}));
        Check.eq("xor missing n", 2, missingNumberXor(new int[]{0, 1}));
        Check.eq("sum", 2, missingNumberSum(new int[]{3, 0, 1}));
        Check.eq("sum missing 0", 0, missingNumberSum(new int[]{1}));
    }
}
