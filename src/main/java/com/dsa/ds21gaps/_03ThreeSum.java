package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <h2>3Sum (LeetCode 15) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given an <b>unsorted</b> integer array, return all <b>unique</b> triplets
 * {@code [a, b, c]} such that {@code a + b + c == 0}. The result must not contain duplicate triplets.
 *
 * <h3>Example</h3>
 * <pre>nums = [-1,0,1,2,-1,-4] → [[-1,-1,2], [-1,0,1]]</pre>
 *
 * <h3>Intuition — Sort + Fix one + Two Pointers</h3>
 * After sorting, fix {@code nums[i]} and find pairs in {@code nums[i+1..n-1]} summing to
 * {@code -nums[i]} with the classic two-pointer technique (Two Sum on sorted array).
 *
 * <h3>Handling duplicates (the part interviewers check)</h3>
 * <ul>
 *   <li>Skip {@code i} if {@code nums[i] == nums[i-1]} (same first element already processed).</li>
 *   <li>After finding a triplet, move {@code left} past equal values and {@code right} past equal values.</li>
 * </ul>
 *
 * <h3>Pruning</h3>
 * If {@code nums[i] > 0}, break — all remaining numbers are positive, no zero sum possible.
 *
 * <h3>Complexity</h3>
 * Time O(n²) (sorting O(n log n) is dominated), space O(1) excluding output (sort may use O(log n)).
 *
 * <h3>Follow-ups</h3>
 * <ul>
 *   <li>3Sum Closest (LC 16): track min |sum − target|.</li>
 *   <li>4Sum (LC 18): add one more outer loop → O(n³). Generalize to kSum recursively.</li>
 *   <li>Hash-set approach also O(n²) but dedup is harder.</li>
 * </ul>
 */
public class _03ThreeSum {

    public static List<List<Integer>> threeSum(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < a.length - 2; i++) {
            if (a[i] > 0) break;
            if (i > 0 && a[i] == a[i - 1]) continue;

            int left = i + 1, right = a.length - 1;
            while (left < right) {
                int sum = a[i] + a[left] + a[right];
                if (sum == 0) {
                    result.add(List.of(a[i], a[left], a[right]));
                    while (left < right && a[left] == a[left + 1]) left++;
                    while (left < right && a[right] == a[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Check.eq("classic", List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)), threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
        Check.eq("all zeros", List.of(List.of(0, 0, 0)), threeSum(new int[]{0, 0, 0, 0}));
        Check.eq("none", List.of(), threeSum(new int[]{0, 1, 1}));
    }
}
