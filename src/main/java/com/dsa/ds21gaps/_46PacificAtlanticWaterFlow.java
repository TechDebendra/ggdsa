package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Pacific Atlantic Water Flow (LeetCode 417) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * An m × n grid of heights. The Pacific touches the top and left edges; the Atlantic touches the
 * bottom and right edges. Water flows from a cell to a 4-neighbour with height ≤ its own.
 * Return all cells from which water can reach <b>both</b> oceans.
 *
 * <h3>Naive</h3>
 * DFS from every cell checking both oceans: O((m·n)²).
 *
 * <h3>Key insight — reverse the flow</h3>
 * Start from each ocean's border and walk <b>uphill</b> (to neighbours with height ≥ current).
 * Every cell reached can drain into that ocean.
 * <ol>
 *   <li>DFS from Pacific borders → {@code pacific[][]}.</li>
 *   <li>DFS from Atlantic borders → {@code atlantic[][]}.</li>
 *   <li>Answer = cells where both are true.</li>
 * </ol>
 *
 * <h3>Complexity</h3>
 * Time O(m · n) — each cell visited at most once per ocean. Space O(m · n).
 */
public class _46PacificAtlanticWaterFlow {

    public static List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        int m = heights.length;
        if (m == 0) return result;
        int n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        for (int r = 0; r < m; r++) {
            climb(heights, pacific, r, 0, Integer.MIN_VALUE);
            climb(heights, atlantic, r, n - 1, Integer.MIN_VALUE);
        }
        for (int c = 0; c < n; c++) {
            climb(heights, pacific, 0, c, Integer.MIN_VALUE);
            climb(heights, atlantic, m - 1, c, Integer.MIN_VALUE);
        }

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (pacific[r][c] && atlantic[r][c]) result.add(List.of(r, c));
            }
        }
        return result;
    }

    private static void climb(int[][] h, boolean[][] seen, int r, int c, int prevHeight) {
        if (r < 0 || c < 0 || r >= h.length || c >= h[0].length) return;
        if (seen[r][c] || h[r][c] < prevHeight) return;
        seen[r][c] = true;
        climb(h, seen, r + 1, c, h[r][c]);
        climb(h, seen, r - 1, c, h[r][c]);
        climb(h, seen, r, c + 1, h[r][c]);
        climb(h, seen, r, c - 1, h[r][c]);
    }

    public static void main(String[] args) {
        int[][] heights = {
                {1, 2, 2, 3, 5},
                {3, 2, 3, 4, 4},
                {2, 4, 5, 3, 1},
                {6, 7, 1, 4, 5},
                {5, 1, 1, 2, 4}};
        Check.eq("classic",
                List.of(List.of(0, 4), List.of(1, 3), List.of(1, 4), List.of(2, 2),
                        List.of(3, 0), List.of(3, 1), List.of(4, 0)),
                pacificAtlantic(heights));
        Check.eq("single cell", List.of(List.of(0, 0)), pacificAtlantic(new int[][]{{1}}));
    }
}
