package com.dsa.ds21gaps;

/**
 * <h2>Candy (LeetCode 135) — 🟠 P1 (Hard)</h2>
 *
 * <h3>Problem</h3>
 * Children stand in a line with ratings. Each child gets ≥ 1 candy, and a child with a higher rating
 * than an <b>adjacent</b> neighbour must get more candies than that neighbour. Minimize the total.
 *
 * <h3>Example</h3>
 * <pre>[1,0,2] → 5 (2,1,2)     [1,2,2] → 4 (1,2,1)</pre>
 *
 * <h3>Approach — two greedy passes</h3>
 * The constraint has two directions; satisfy each independently, then combine:
 * <ol>
 *   <li><b>Left → right:</b> if {@code r[i] > r[i−1]} then {@code c[i] = c[i−1] + 1}, else 1.
 *       (satisfies the left-neighbour rule)</li>
 *   <li><b>Right → left:</b> if {@code r[i] > r[i+1]} then {@code c[i] = max(c[i], c[i+1] + 1)}.
 *       (satisfies the right-neighbour rule without breaking the first)</li>
 * </ol>
 * Taking the max keeps both constraints true and is minimal, because each value is the length of the
 * longest strictly increasing run ending at i from either side.
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(n). (An O(1)-space slope-counting solution exists — mention only.)
 *
 * <h3>Note</h3>
 * Equal ratings impose <b>no</b> constraint (hence [1,2,2] → 1,2,1).
 */
public class _50Candy {

    public static int candy(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        java.util.Arrays.fill(candies, 1);
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) candies[i] = candies[i - 1] + 1;
        }
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) candies[i] = Math.max(candies[i], candies[i + 1] + 1);
        }
        int total = 0;
        for (int c : candies) total += c;
        return total;
    }

    public static void main(String[] args) {
        Check.eq("valley", 5, candy(new int[]{1, 0, 2}));
        Check.eq("equal ratings", 4, candy(new int[]{1, 2, 2}));
        Check.eq("decreasing", 15, candy(new int[]{5, 4, 3, 2, 1}));
        Check.eq("peak", 9, candy(new int[]{1, 2, 3, 2, 1}));
    }
}
