package com.dsa.ds21gaps;

/**
 * <h2>Matrix Chain Multiplication (GFG) — 🟠 P1 (Interval DP archetype)</h2>
 *
 * <h3>Problem</h3>
 * Matrices A1..An where Ai has dimensions {@code dims[i−1] × dims[i]}. Multiplication is associative,
 * so the parenthesization doesn't change the result but changes the cost. Multiplying p×q by q×r costs
 * p·q·r scalar multiplications. Find the minimum total cost.
 * <pre>dims = [10, 30, 5, 60] → 4500   ((A1·A2)·A3 = 10·30·5 + 10·5·60)</pre>
 *
 * <h3>Interval DP</h3>
 * {@code dp[i][j]} = min cost to multiply Ai..Aj. Try every split k (i ≤ k &lt; j):
 * <pre>dp[i][j] = min over k of  dp[i][k] + dp[k+1][j] + dims[i−1] · dims[k] · dims[j]</pre>
 * dp[i][i] = 0. Fill by increasing chain length so sub-intervals are ready.
 *
 * <h3>Complexity</h3>
 * Time O(n³), space O(n²).
 *
 * <h3>Why it matters</h3>
 * It is the template for all "split an interval at k" problems:
 * Burst Balloons ({@link _66BurstBalloons}), Palindrome Partitioning II, Minimum Cost to Cut a Stick
 * (LC 1547), Boolean Parenthesization, Optimal BST.
 * Also used in query optimizers for join ordering.
 */
public class _65MatrixChainMultiplication {

    public static int matrixChainOrder(int[] dims) {
        int n = dims.length - 1;
        int[][] dp = new int[n + 1][n + 1];
        for (int len = 2; len <= n; len++) {
            for (int i = 1; i + len - 1 <= n; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k + 1][j] + dims[i - 1] * dims[k] * dims[j];
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }
        return dp[1][n];
    }

    public static void main(String[] args) {
        Check.eq("3 matrices", 4500, matrixChainOrder(new int[]{10, 30, 5, 60}));
        Check.eq("GFG", 26000, matrixChainOrder(new int[]{40, 20, 30, 10, 30}));
        Check.eq("4 matrices", 30, matrixChainOrder(new int[]{1, 2, 3, 4, 3}));
        Check.eq("single matrix", 0, matrixChainOrder(new int[]{10, 20}));
    }
}
