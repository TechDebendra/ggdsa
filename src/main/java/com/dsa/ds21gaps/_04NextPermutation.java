package com.dsa.ds21gaps;

/**
 * <h2>Next Permutation (LeetCode 31) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Rearrange {@code nums} in-place into the lexicographically next greater permutation.
 * If it is the largest permutation, rearrange to the smallest (ascending order).
 *
 * <h3>Examples</h3>
 * <pre>
 * [1,2,3] → [1,3,2]
 * [3,2,1] → [1,2,3]
 * [1,3,5,4,2] → [1,4,2,3,5]
 * </pre>
 *
 * <h3>Intuition</h3>
 * The longest non-increasing suffix is already the "largest" arrangement of those elements.
 * To get the next permutation we must increase the element just before that suffix (the pivot)
 * by the smallest possible amount, then make the suffix as small as possible.
 *
 * <h3>Algorithm</h3>
 * <ol>
 *   <li>From the right, find first index {@code i} with {@code nums[i] < nums[i+1]} (the pivot).</li>
 *   <li>If found, from the right find first {@code j} with {@code nums[j] > nums[i]}; swap(i, j).</li>
 *   <li>Reverse the suffix {@code nums[i+1..n-1]} (it is non-increasing, reversing makes it ascending).</li>
 * </ol>
 *
 * <h3>Dry run: [1,3,5,4,2]</h3>
 * <pre>
 * pivot i=1 (3 &lt; 5); rightmost &gt; 3 is 4 (j=3) → swap → [1,4,5,3,2]
 * reverse suffix [5,3,2] → [1,4,2,3,5]
 * </pre>
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(1).
 *
 * <h3>Follow-ups</h3>
 * Previous permutation (mirror the comparisons); k-th permutation (factorial number system, LC 60).
 */
public class _04NextPermutation {

    public static void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;

        if (i >= 0) {
            int j = nums.length - 1;
            while (nums[j] <= nums[i]) j--;
            swap(nums, i, j);
        }
        reverse(nums, i + 1, nums.length - 1);
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    private static void reverse(int[] a, int l, int r) {
        while (l < r) swap(a, l++, r--);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        nextPermutation(a);
        Check.eq("[1,2,3]", new int[]{1, 3, 2}, a);

        int[] b = {3, 2, 1};
        nextPermutation(b);
        Check.eq("last perm wraps", new int[]{1, 2, 3}, b);

        int[] c = {1, 3, 5, 4, 2};
        nextPermutation(c);
        Check.eq("[1,3,5,4,2]", new int[]{1, 4, 2, 3, 5}, c);

        int[] d = {1, 5, 1};
        nextPermutation(d);
        Check.eq("duplicates", new int[]{5, 1, 1}, d);
    }
}
