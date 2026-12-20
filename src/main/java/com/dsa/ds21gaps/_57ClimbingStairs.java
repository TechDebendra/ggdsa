package com.dsa.ds21gaps;

/**
 * <h2>Climbing Stairs (LeetCode 70) and Min Cost Climbing Stairs (LeetCode 746) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * You can climb 1 or 2 steps at a time. How many distinct ways reach step n?
 *
 * <h3>Recurrence — the "hello world" of DP</h3>
 * To stand on step i, the last move came from i−1 or i−2:
 * <pre>ways(i) = ways(i − 1) + ways(i − 2),   ways(0) = 1, ways(1) = 1</pre>
 * This is the Fibonacci sequence shifted by one.
 *
 * <h3>Progression to show in an interview</h3>
 * <ol>
 *   <li>Plain recursion — O(2^n) (overlapping subproblems).</li>
 *   <li>Memoization (top-down) — O(n) time, O(n) space.</li>
 *   <li>Tabulation (bottom-up) — O(n) time, O(n) space.</li>
 *   <li><b>Space optimized</b> — only the last two values are needed → O(1) space (implemented).</li>
 *   <li>(Bonus) Matrix exponentiation — O(log n).</li>
 * </ol>
 *
 * <h3>Generalization</h3>
 * Steps from a set S: {@code ways(i) = Σ ways(i − s)} for s ∈ S — this is Combination Sum IV (LC 377)
 * (order matters). Order-insensitive version is Coin Change II (LC 518).
 *
 * <h3>Min Cost Climbing Stairs</h3>
 * {@code dp[i] = cost[i] + min(dp[i−1], dp[i−2])}; answer {@code min(dp[n−1], dp[n−2])}.
 */
public class _57ClimbingStairs {

    public static int climbStairs(int n) {
        int prev2 = 1, prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int cur = prev1 + prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static int climbWithSteps(int n, int[] steps) {
        int[] ways = new int[n + 1];
        ways[0] = 1;
        for (int i = 1; i <= n; i++) {
            for (int s : steps) if (i >= s) ways[i] += ways[i - s];
        }
        return ways[n];
    }

    public static int minCostClimbingStairs(int[] cost) {
        int a = 0, b = 0;
        for (int i = 2; i <= cost.length; i++) {
            int cur = Math.min(b + cost[i - 1], a + cost[i - 2]);
            a = b;
            b = cur;
        }
        return b;
    }

    public static void main(String[] args) {
        Check.eq("n=2", 2, climbStairs(2));
        Check.eq("n=5", 8, climbStairs(5));
        Check.eq("n=1", 1, climbStairs(1));
        Check.eq("steps {1,2,3} n=4", 7, climbWithSteps(4, new int[]{1, 2, 3}));
        Check.eq("min cost", 15, minCostClimbingStairs(new int[]{10, 15, 20}));
        Check.eq("min cost 2", 6, minCostClimbingStairs(new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1}));
    }
}
