package com.dsa.ds21gaps;

/**
 * <h2>Find Minimum in Rotated Sorted Array (LeetCode 153 / 154) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * A sorted array of unique elements was rotated at an unknown pivot. Find the minimum in O(log n).
 *
 * <h3>Example</h3>
 * <pre>[4,5,6,7,0,1,2] → 0</pre>
 *
 * <h3>Intuition</h3>
 * Compare {@code nums[mid]} with {@code nums[right]}:
 * <ul>
 *   <li>{@code nums[mid] > nums[right]} → the "drop" (minimum) is strictly to the right of mid → {@code left = mid + 1}.</li>
 *   <li>otherwise the right half [mid..right] is sorted, so the minimum is at mid or to its left → {@code right = mid}.</li>
 * </ul>
 * Loop ends when {@code left == right}, which is the index of the minimum (also = rotation count).
 *
 * <h3>Why compare with right (not left)?</h3>
 * Comparing with {@code nums[left]} is ambiguous when the array is not rotated at all.
 *
 * <h3>Duplicates (LC 154)</h3>
 * When {@code nums[mid] == nums[right]} we cannot decide, so shrink {@code right--}.
 * Worst case becomes O(n) (e.g. [1,1,1,0,1,1]).
 *
 * <h3>Complexity</h3>
 * Time O(log n) (O(n) worst-case with duplicates), space O(1).
 */
public class _06FindMinimumInRotatedSortedArray {

    public static int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return nums[left];
    }

    public static int findMinWithDuplicates(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) left = mid + 1;
            else if (nums[mid] < nums[right]) right = mid;
            else right--;
        }
        return nums[left];
    }

    public static void main(String[] args) {
        Check.eq("rotated", 0, findMin(new int[]{4, 5, 6, 7, 0, 1, 2}));
        Check.eq("not rotated", 1, findMin(new int[]{1, 2, 3, 4}));
        Check.eq("two elements", 1, findMin(new int[]{2, 1}));
        Check.eq("duplicates", 0, findMinWithDuplicates(new int[]{1, 1, 1, 0, 1, 1}));
    }
}
