package com.dsa.ds21gaps;

/**
 * <h2>Word Search (LeetCode 79) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given an m × n grid of letters and a word, return true if the word can be formed by sequentially
 * adjacent cells (horizontal/vertical). The same cell may not be used twice.
 *
 * <h3>Example</h3>
 * <pre>
 * A B C E
 * S F C S
 * A D E E     "ABCCED" → true, "SEE" → true, "ABCB" → false
 * </pre>
 *
 * <h3>Approach — DFS + backtracking from every cell</h3>
 * <ol>
 *   <li>For each cell matching word[0], start DFS(r, c, index).</li>
 *   <li>DFS: out of bounds or {@code board[r][c] != word[index]} → false.
 *       index == last → true.</li>
 *   <li>Mark the cell visited <b>in place</b> (e.g. replace with '#'), recurse in 4 directions,
 *       then <b>restore</b> it (backtrack).</li>
 * </ol>
 *
 * <h3>Complexity</h3>
 * Time O(m · n · 3^L) — after the first step each cell has at most 3 unvisited neighbours.
 * Space O(L) recursion.
 *
 * <h3>Pruning tricks (worth mentioning)</h3>
 * <ul>
 *   <li>If the board has fewer occurrences of some letter than the word needs → false immediately.</li>
 *   <li>If the last letter is rarer than the first on the board, search the reversed word.</li>
 * </ul>
 *
 * <h3>Follow-up</h3>
 * Many words → Word Search II with a Trie ({@link _77WordSearchII}).
 */
public class _53WordSearch {

    public static boolean exist(char[][] board, String word) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (dfs(board, word, r, c, 0)) return true;
            }
        }
        return false;
    }

    private static boolean dfs(char[][] b, String word, int r, int c, int index) {
        if (r < 0 || c < 0 || r >= b.length || c >= b[0].length || b[r][c] != word.charAt(index)) {
            return false;
        }
        if (index == word.length() - 1) return true;
        char saved = b[r][c];
        b[r][c] = '#';
        boolean found = dfs(b, word, r + 1, c, index + 1)
                || dfs(b, word, r - 1, c, index + 1)
                || dfs(b, word, r, c + 1, index + 1)
                || dfs(b, word, r, c - 1, index + 1);
        b[r][c] = saved;
        return found;
    }

    public static void main(String[] args) {
        char[][] board = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        Check.eq("ABCCED", true, exist(board, "ABCCED"));
        Check.eq("SEE", true, exist(board, "SEE"));
        Check.eq("ABCB (reuse)", false, exist(board, "ABCB"));
        Check.eq("board restored", 'A', board[0][0]);
    }
}
