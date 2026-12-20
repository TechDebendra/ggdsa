package com.dsa.ds21gaps;

/**
 * <h2>Search a 2D Matrix (LeetCode 74) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * An m × n matrix has rows sorted left-to-right, and the first element of each row is greater than
 * the last element of the previous row. Determine whether {@code target} exists.
 *
 * <h3>Intuition</h3>
 * Such a matrix is just a sorted 1-D array of length m·n written row by row. Binary search over the
 * virtual index {@code k ∈ [0, m·n − 1]} and map it to a cell:
 * <pre>row = k / n,  col = k % n</pre>
 *
 * <h3>Contrast with LC 240 (already in ds7matrix._06)</h3>
 * LC 240 only guarantees each row and each column is sorted, so the staircase search from the
 * top-right corner (O(m + n)) is used there. Here the stronger ordering allows O(log(m·n)).
 *
 * <h3>Complexity</h3>
 * Time O(log(m·n)), space O(1).
 */
public class _07SearchA2DMatrix {

    public static boolean searchMatrix(int[][] matrix, int target) {
        if (matrix.length == 0 || matrix[0].length == 0) return false;
        int m = matrix.length, n = matrix[0].length;
        int low = 0, high = m * n - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int value = matrix[mid / n][mid % n];
            if (value == target) return true;
            if (value < target) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] m = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        Check.eq("found", true, searchMatrix(m, 3));
        Check.eq("not found", false, searchMatrix(m, 13));
        Check.eq("last cell", true, searchMatrix(m, 60));
    }
}
