package com.dsa.ds21gaps;

/**
 * <h2>Merge Sorted Array In-Place (LeetCode 88) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * {@code nums1} has length m + n: the first m elements are sorted values, the last n are empty
 * placeholders (0). {@code nums2} has n sorted values. Merge nums2 into nums1 in sorted order, in-place.
 *
 * <h3>Example</h3>
 * <pre>nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3 → [1,2,2,3,5,6]</pre>
 *
 * <h3>Intuition — fill from the back</h3>
 * Filling from the front would overwrite unread nums1 values. The tail of nums1 is free space,
 * so compare the <b>largest</b> remaining elements and write them at the end.
 *
 * <h3>Algorithm</h3>
 * Three pointers: {@code i = m-1}, {@code j = n-1}, {@code k = m+n-1}. While j ≥ 0, place the
 * larger of nums1[i] and nums2[j] at nums1[k]. Leftover nums1 elements are already in place.
 *
 * <h3>Complexity</h3>
 * Time O(m + n), space O(1).
 *
 * <h3>Follow-up</h3>
 * Merge without extra space when both arrays are separate (GFG "Merge Without Extra Space"):
 * gap method (shell-sort idea) in O((m+n) log(m+n)).
 */
public class _11MergeSortedArrayInPlace {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1, j = n - 1, k = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 0, 0, 0};
        merge(a, 3, new int[]{2, 5, 6}, 3);
        Check.eq("classic", new int[]{1, 2, 2, 3, 5, 6}, a);

        int[] b = {0};
        merge(b, 0, new int[]{1}, 1);
        Check.eq("empty nums1", new int[]{1}, b);

        int[] c = {4, 5, 6, 0, 0, 0};
        merge(c, 3, new int[]{1, 2, 3}, 3);
        Check.eq("all nums2 smaller", new int[]{1, 2, 3, 4, 5, 6}, c);
    }
}
