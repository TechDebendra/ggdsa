package com.dsa.ds21gaps;

/**
 * <h2>Partition Equal Subset Sum (LeetCode 416) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Can the array be split into two subsets with equal sums?
 * <pre>[1,5,11,5] → true ([1,5,5] and [11])     [1,2,3,5] → false</pre>
 *
 * <h3>Reduction</h3>
 * If total is odd → false. Otherwise, is there a subset summing to {@code total / 2}?
 * That is the classic <b>Subset Sum</b> = 0/1 Knapsack with boolean values.
 *
 * <h3>DP</h3>
 * {@code dp[j]} = can some subset of processed elements sum to j. Initially dp[0] = true.
 * For each num, for j from target <b>down to</b> num: {@code dp[j] |= dp[j − num]}.
 * <p><b>Why iterate j downwards?</b> So each number is used at most once: dp[j − num] still holds the
 * value from the previous item. Iterating upwards would allow reuse (unbounded knapsack).
 *
 * <h3>Complexity</h3>
 * Time O(n · target), space O(target). Pseudo-polynomial.
 *
 * <h3>Alternative</h3>
 * {@code BitSet} / bitmask shifting: {@code bits |= bits << num} — very fast in practice.
 *
 * <h3>Family (all 0/1 knapsack on sums)</h3>
 * Target Sum ({@link _64TargetSum}), Last Stone Weight II (LC 1049), Count subsets with sum K,
 * Minimum subset-sum difference.
 */
public class _58PartitionEqualSubsetSum {

    public static boolean canPartition(int[] nums) {
        int total = 0;
        for (int n : nums) total += n;
        if (total % 2 != 0) return false;
        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
            if (dp[target]) return true;
        }
        return dp[target];
    }

    /** Minimum possible |sum(A) − sum(B)| over all 2-way partitions (GFG). */
    public static int minSubsetSumDifference(int[] nums) {
        int total = 0;
        for (int n : nums) total += n;
        boolean[] dp = new boolean[total / 2 + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int j = total / 2; j >= num; j--) dp[j] |= dp[j - num];
        }
        for (int j = total / 2; j >= 0; j--) {
            if (dp[j]) return total - 2 * j;
        }
        return total;
    }

    public static void main(String[] args) {
        Check.eq("true", true, canPartition(new int[]{1, 5, 11, 5}));
        Check.eq("false", false, canPartition(new int[]{1, 2, 3, 5}));
        Check.eq("odd total", false, canPartition(new int[]{1, 2}));
        Check.eq("each used once", false, canPartition(new int[]{2, 4}));
        Check.eq("min difference", 1, minSubsetSumDifference(new int[]{1, 6, 11, 5}));
    }
}
