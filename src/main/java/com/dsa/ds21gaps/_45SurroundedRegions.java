package com.dsa.ds21gaps;

/**
 * <h2>Surrounded Regions (LeetCode 130) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Given a board of 'X' and 'O', capture all regions of 'O' that are completely surrounded by 'X'
 * (flip them to 'X'). An 'O' connected (4-directionally) to the <b>border</b> is never captured.
 *
 * <h3>Example</h3>
 * <pre>
 * X X X X        X X X X
 * X O O X   →    X X X X
 * X X O X        X X X X
 * X O X X        X O X X   (bottom 'O' touches the border → safe)
 * </pre>
 *
 * <h3>Key insight — reverse thinking</h3>
 * Instead of asking "is this region surrounded?" (hard), find what is <b>not</b> surrounded:
 * every 'O' reachable from a border 'O'.
 * <ol>
 *   <li>DFS/BFS from every border 'O', marking reachable cells as safe ('S').</li>
 *   <li>Scan the board: remaining 'O' → 'X' (captured); 'S' → 'O' (restore).</li>
 * </ol>
 *
 * <h3>Complexity</h3>
 * Time O(m · n), space O(m · n) recursion worst case (use BFS or DSU for very large boards to avoid
 * StackOverflowError).
 *
 * <h3>Same "flood from border" technique</h3>
 * Number of Enclaves (LC 1020), Pacific Atlantic Water Flow ({@link _46PacificAtlanticWaterFlow}),
 * Number of Closed Islands (LC 1254).
 */
public class _45SurroundedRegions {

    public static void solve(char[][] board) {
        int m = board.length;
        if (m == 0) return;
        int n = board[0].length;
        for (int r = 0; r < m; r++) {
            markSafe(board, r, 0);
            markSafe(board, r, n - 1);
        }
        for (int c = 0; c < n; c++) {
            markSafe(board, 0, c);
            markSafe(board, m - 1, c);
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'O') board[r][c] = 'X';
                else if (board[r][c] == 'S') board[r][c] = 'O';
            }
        }
    }

    private static void markSafe(char[][] b, int r, int c) {
        if (r < 0 || c < 0 || r >= b.length || c >= b[0].length || b[r][c] != 'O') return;
        b[r][c] = 'S';
        markSafe(b, r + 1, c);
        markSafe(b, r - 1, c);
        markSafe(b, r, c + 1);
        markSafe(b, r, c - 1);
    }

    private static char[][] grid(String... rows) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        return g;
    }

    public static void main(String[] args) {
        char[][] b = grid("XXXX", "XOOX", "XXOX", "XOXX");
        solve(b);
        Check.eq("classic", grid("XXXX", "XXXX", "XXXX", "XOXX"), b);

        char[][] b2 = grid("OOO", "OXO", "OOO");
        solve(b2);
        Check.eq("all border-connected", grid("OOO", "OXO", "OOO"), b2);

        char[][] b3 = grid("XXX", "XOX", "XXX");
        solve(b3);
        Check.eq("single captured", grid("XXX", "XXX", "XXX"), b3);
    }
}
