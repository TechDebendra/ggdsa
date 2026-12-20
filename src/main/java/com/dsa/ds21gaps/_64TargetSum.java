package com.dsa.ds21gaps;

/**
 * <h2>Target Sum (LeetCode 494) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Assign '+' or '−' to each number so the expression equals target. Count the assignments.
 * <pre>nums = [1,1,1,1,1], target = 3 → 5</pre>
 *
 * <h3>Brute force</h3>
 * 2^n sign combinations — fine for n ≤ 20, a good starting point to state.
 *
 * <h3>Key reduction — to "count subsets with a given sum"</h3>
 * Let P = sum of '+' numbers, N = sum of '−' numbers.
 * <pre>
 * P − N = target
 * P + N = total
 * ⇒ P = (target + total) / 2
 * </pre>
 * So count subsets with sum P. Invalid if {@code target + total} is odd or {@code |target| > total}.
 *
 * <h3>DP (0/1 knapsack counting)</h3>
 * {@code dp[j]} = number of subsets with sum j; dp[0] = 1. For each num, j from P down to num:
 * {@code dp[j] += dp[j − num]}. Zeros are naturally handled (each zero doubles the count — both
 * +0 and −0).
 *
 * <h3>Complexity</h3>
 * Time O(n · P), space O(P).
 *
 * <h3>Same reduction</h3>
 * Count partitions with given difference (GFG), Last Stone Weight II (LC 1049).
 */
public class _64TargetSum {

    public static int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int n : nums) total += n;
        if (Math.abs(target) > total || (target + total) % 2 != 0) return 0;
        int p = (target + total) / 2;
        int[] dp = new int[p + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int j = p; j >= num; j--) dp[j] += dp[j - num];
        }
        return dp[p];
    }

    public static int findTargetSumWaysBrute(int[] nums, int target) {
        return brute(nums, 0, 0, target);
    }

    private static int brute(int[] nums, int i, int sum, int target) {
        if (i == nums.length) return sum == target ? 1 : 0;
        return brute(nums, i + 1, sum + nums[i], target) + brute(nums, i + 1, sum - nums[i], target);
    }

    public static void main(String[] args) {
        Check.eq("classic", 5, findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3));
        Check.eq("single", 1, findTargetSumWays(new int[]{1}, 1));
        Check.eq("impossible", 0, findTargetSumWays(new int[]{1}, 2));
        Check.eq("zeros double count", 4, findTargetSumWays(new int[]{0, 0, 1}, 1));
        Check.eq("negative target", findTargetSumWaysBrute(new int[]{1, 2, 3, 4}, -2),
                findTargetSumWays(new int[]{1, 2, 3, 4}, -2));
    }
}
