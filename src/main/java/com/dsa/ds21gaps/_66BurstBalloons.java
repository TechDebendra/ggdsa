package com.dsa.ds21gaps;

/**
 * <h2>Burst Balloons (LeetCode 312) — 🟠 P1 (Hard, interval DP)</h2>
 *
 * <h3>Problem</h3>
 * Bursting balloon i earns {@code nums[left] · nums[i] · nums[right]} where left/right are its current
 * neighbours (out of bounds = 1). Find the maximum coins after bursting all balloons.
 * <pre>[3,1,5,8] → 167   (3·1·5 + 3·5·8 + 1·3·8 + 1·8·1)</pre>
 *
 * <h3>Key insight — think about the LAST balloon to burst</h3>
 * Choosing the <i>first</i> balloon makes subproblems dependent (neighbours change). Instead, fix k as
 * the <b>last</b> balloon burst in the open interval (i, j): when k is burst, all others in (i, j) are
 * gone, so its neighbours are exactly i and j — and the left part (i, k) and right part (k, j) become
 * independent.
 *
 * <h3>DP</h3>
 * Pad: {@code a = [1, nums..., 1]}. {@code dp[i][j]} = max coins from bursting everything strictly
 * between i and j.
 * <pre>dp[i][j] = max over i &lt; k &lt; j of  dp[i][k] + a[i]·a[k]·a[j] + dp[k][j]</pre>
 * Answer: dp[0][n+1]. Fill by increasing gap length.
 *
 * <h3>Complexity</h3>
 * Time O(n³), space O(n²).
 *
 * <h3>Lesson</h3>
 * When choices change future state, reverse the order of decisions ("last action") to decouple
 * subproblems. Same idea: Minimum Cost to Cut a Stick (LC 1547), Strange Printer (LC 664).
 */
public class _66BurstBalloons {

    public static int maxCoins(int[] nums) {
        int n = nums.length;
        int[] a = new int[n + 2];
        a[0] = a[n + 1] = 1;
        System.arraycopy(nums, 0, a, 1, n);

        int[][] dp = new int[n + 2][n + 2];
        for (int gap = 2; gap <= n + 1; gap++) {
            for (int i = 0; i + gap <= n + 1; i++) {
                int j = i + gap;
                for (int k = i + 1; k < j; k++) {
                    dp[i][j] = Math.max(dp[i][j], dp[i][k] + a[i] * a[k] * a[j] + dp[k][j]);
                }
            }
        }
        return dp[0][n + 1];
    }

    public static void main(String[] args) {
        Check.eq("classic", 167, maxCoins(new int[]{3, 1, 5, 8}));
        Check.eq("two", 10, maxCoins(new int[]{1, 5}));
        Check.eq("single", 7, maxCoins(new int[]{7}));
    }
}
