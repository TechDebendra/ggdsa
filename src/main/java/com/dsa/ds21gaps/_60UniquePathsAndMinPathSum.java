package com.dsa.ds21gaps;

/**
 * <h2>Unique Paths (LeetCode 62/63) and Minimum Path Sum (LeetCode 64) — 🔴 P0</h2>
 *
 * <h3>Unique Paths</h3>
 * A robot at the top-left of an m × n grid moves only right or down. Count paths to the bottom-right.
 * <pre>dp[r][c] = dp[r−1][c] + dp[r][c−1],  first row/column = 1</pre>
 * Space-optimized to one row: {@code row[c] += row[c−1]}. Time O(m·n), space O(n).
 * <p><b>Math shortcut:</b> any path is m−1 downs and n−1 rights in some order → C(m+n−2, m−1).
 *
 * <h3>Unique Paths II — with obstacles</h3>
 * Same recurrence but {@code dp = 0} on obstacle cells. Watch the first row/column: an obstacle blocks
 * everything after it.
 *
 * <h3>Minimum Path Sum</h3>
 * Each cell has a cost; minimize the sum along a right/down path.
 * <pre>dp[r][c] = grid[r][c] + min(dp[r−1][c], dp[r][c−1])</pre>
 * Time O(m·n), space O(n) (or O(1) by overwriting the grid if allowed).
 *
 * <h3>Grid DP family</h3>
 * Dungeon Game (LC 174, solve backwards), Cherry Pickup (LC 741), Triangle (LC 120), Maximal Square (LC 221).
 */
public class _60UniquePathsAndMinPathSum {

    public static int uniquePaths(int m, int n) {
        int[] row = new int[n];
        java.util.Arrays.fill(row, 1);
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) row[c] += row[c - 1];
        }
        return row[n - 1];
    }

    public static long uniquePathsCombinatorics(int m, int n) {
        long result = 1;
        int k = Math.min(m - 1, n - 1), total = m + n - 2;
        for (int i = 1; i <= k; i++) {
            result = result * (total - k + i) / i;
        }
        return result;
    }

    public static int uniquePathsWithObstacles(int[][] grid) {
        int n = grid[0].length;
        int[] row = new int[n];
        row[0] = grid[0][0] == 1 ? 0 : 1;
        for (int[] cells : grid) {
            for (int c = 0; c < n; c++) {
                if (cells[c] == 1) row[c] = 0;
                else if (c > 0) row[c] += row[c - 1];
            }
        }
        return row[n - 1];
    }

    public static int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (r == 0 && c == 0) dp[c] = grid[0][0];
                else if (r == 0) dp[c] = dp[c - 1] + grid[r][c];
                else if (c == 0) dp[c] = dp[c] + grid[r][c];
                else dp[c] = Math.min(dp[c], dp[c - 1]) + grid[r][c];
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        Check.eq("3x7", 28, uniquePaths(3, 7));
        Check.eq("3x2", 3, uniquePaths(3, 2));
        Check.eq("combinatorics 3x7", 28L, uniquePathsCombinatorics(3, 7));
        Check.eq("obstacle", 2, uniquePathsWithObstacles(new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}));
        Check.eq("blocked start", 0, uniquePathsWithObstacles(new int[][]{{1}}));
        Check.eq("min path sum", 7, minPathSum(new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
        Check.eq("min path sum 2", 12, minPathSum(new int[][]{{1, 2, 3}, {4, 5, 6}}));
    }
}
