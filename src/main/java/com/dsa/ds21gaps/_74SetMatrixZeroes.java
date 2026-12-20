package com.dsa.ds21gaps;

/**
 * <h2>Set Matrix Zeroes (LeetCode 73) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * If an element is 0, set its entire row and column to 0, <b>in place</b>.
 *
 * <h3>Progression</h3>
 * <ol>
 *   <li>Copy the matrix: O(m·n) extra space.</li>
 *   <li>Two marker arrays {@code rows[m]}, {@code cols[n]}: O(m + n) space.</li>
 *   <li><b>O(1) space (implemented):</b> use the first row and first column of the matrix itself as the
 *       marker arrays.</li>
 * </ol>
 *
 * <h3>O(1) algorithm</h3>
 * <ol>
 *   <li>Remember whether the first row and first column themselves contain a zero
 *       ({@code firstRowZero}, {@code firstColZero}) — their cells are about to be overwritten as markers.</li>
 *   <li>For every cell (r ≥ 1, c ≥ 1) that is 0: set {@code m[r][0] = 0} and {@code m[0][c] = 0}.</li>
 *   <li>For every cell (r ≥ 1, c ≥ 1): zero it if its row marker or column marker is 0.</li>
 *   <li>Finally zero the first row / first column if the saved flags say so.</li>
 * </ol>
 * Order matters: process the inner cells <b>before</b> the first row/column, otherwise markers get
 * corrupted.
 *
 * <h3>Complexity</h3>
 * Time O(m · n), space O(1).
 */
public class _74SetMatrixZeroes {

    public static void setZeroes(int[][] m) {
        int rows = m.length, cols = m[0].length;
        boolean firstRowZero = false, firstColZero = false;
        for (int c = 0; c < cols; c++) if (m[0][c] == 0) firstRowZero = true;
        for (int[] row : m) if (row[0] == 0) firstColZero = true;

        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (m[r][c] == 0) {
                    m[r][0] = 0;
                    m[0][c] = 0;
                }
            }
        }
        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (m[r][0] == 0 || m[0][c] == 0) m[r][c] = 0;
            }
        }
        if (firstRowZero) for (int c = 0; c < cols; c++) m[0][c] = 0;
        if (firstColZero) for (int[] row : m) row[0] = 0;
    }

    public static void main(String[] args) {
        int[][] a = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        setZeroes(a);
        Check.eq("center", new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}, a);

        int[][] b = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
        setZeroes(b);
        Check.eq("first row zeros", new int[][]{{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}}, b);

        int[][] c = {{1, 2}, {0, 4}};
        setZeroes(c);
        Check.eq("first column zero", new int[][]{{0, 2}, {0, 0}}, c);
    }
}
