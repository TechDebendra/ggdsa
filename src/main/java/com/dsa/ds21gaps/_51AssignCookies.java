package com.dsa.ds21gaps;

import java.util.Arrays;

/**
 * <h2>Assign Cookies (LeetCode 455) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Child i is content if given a cookie of size ≥ greed {@code g[i]}. Each child gets at most one
 * cookie. Maximize the number of content children.
 *
 * <h3>Example</h3>
 * <pre>g = [1,2,3], s = [1,1] → 1      g = [1,2], s = [1,2,3] → 2</pre>
 *
 * <h3>Greedy — smallest sufficient cookie to the least greedy child</h3>
 * Sort both. Two pointers: if cookie {@code s[j]} satisfies child {@code g[i]}, assign it (i++);
 * always move to the next cookie (j++). A cookie too small for the least greedy remaining child is
 * useless for everyone, so discarding it is safe.
 *
 * <h3>Why greedy is optimal (exchange argument)</h3>
 * Suppose an optimal solution gives the least greedy child a larger cookie than the smallest
 * sufficient one. Swapping them never decreases the number of content children, so the greedy
 * choice is part of some optimal solution.
 *
 * <h3>Complexity</h3>
 * Time O(n log n + m log m), space O(1) extra (sorting in place).
 */
public class _51AssignCookies {

    public static int findContentChildren(int[] greed, int[] cookies) {
        int[] g = greed.clone(), s = cookies.clone();
        Arrays.sort(g);
        Arrays.sort(s);
        int child = 0;
        for (int j = 0; j < s.length && child < g.length; j++) {
            if (s[j] >= g[child]) child++;
        }
        return child;
    }

    public static void main(String[] args) {
        Check.eq("one content", 1, findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1}));
        Check.eq("all content", 2, findContentChildren(new int[]{1, 2}, new int[]{1, 2, 3}));
        Check.eq("no cookies", 0, findContentChildren(new int[]{1}, new int[]{}));
        Check.eq("unsorted", 2, findContentChildren(new int[]{10, 9, 8, 7}, new int[]{5, 6, 7, 8}));
    }
}
