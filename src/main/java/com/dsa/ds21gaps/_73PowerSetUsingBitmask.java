package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Power Set using Bitmask (LeetCode 78, iterative) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Generate all 2^n subsets of n distinct elements.
 *
 * <h3>Idea — each integer 0 .. 2^n − 1 is a subset</h3>
 * Bit j of mask = 1 ⇔ element j is included. Counting from 0 to 2^n − 1 enumerates every combination
 * exactly once.
 * <pre>
 * nums = [a,b,c]
 * 000 → []    001 → [a]    010 → [b]    011 → [a,b]
 * 100 → [c]   101 → [a,c]  110 → [b,c]  111 → [a,b,c]
 * </pre>
 *
 * <h3>Complexity</h3>
 * Time O(n · 2^n), space O(n · 2^n) output. Only practical for n ≤ ~20; for n ≤ 30 use {@code 1 << n}
 * with int, beyond that long masks.
 *
 * <h3>Bitmask vs backtracking</h3>
 * Bitmask is iterative (no recursion), easy to reason about, and doubles as DP state for problems like
 * Travelling Salesman (dp[mask][i]), Partition to K Equal Sum Subsets (LC 698), and
 * "meet in the middle" (split into two halves of 2^(n/2)).
 *
 * <h3>Bonus — iterate submasks of a mask</h3>
 * {@code for (int s = mask; s > 0; s = (s − 1) & mask)} visits all non-empty submasks; summing over all
 * masks is O(3^n).
 */
public class _73PowerSetUsingBitmask {

    public static List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>(1 << n);
        for (int mask = 0; mask < (1 << n); mask++) {
            List<Integer> subset = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) != 0) subset.add(nums[j]);
            }
            result.add(subset);
        }
        return result;
    }

    public static int countSubmasks(int mask) {
        int count = 0;
        for (int s = mask; s > 0; s = (s - 1) & mask) count++;
        return count;
    }

    public static void main(String[] args) {
        Check.eq("[1,2,3]",
                List.of(List.of(), List.of(1), List.of(2), List.of(1, 2), List.of(3), List.of(1, 3),
                        List.of(2, 3), List.of(1, 2, 3)),
                subsets(new int[]{1, 2, 3}));
        Check.eq("empty", List.of(List.of()), subsets(new int[]{}));
        Check.eq("submasks of 1011b", 7, countSubmasks(0b1011));
    }
}
