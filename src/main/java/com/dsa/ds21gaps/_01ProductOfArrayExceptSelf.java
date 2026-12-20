package com.dsa.ds21gaps;

/**
 * <h2>Product of Array Except Self (LeetCode 238) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given an integer array {@code nums}, return an array {@code answer} where {@code answer[i]}
 * is the product of all elements of {@code nums} except {@code nums[i]}.
 * You must solve it in O(n) time <b>without using division</b>.
 *
 * <h3>Example</h3>
 * <pre>
 * nums   = [1, 2, 3, 4]
 * answer = [24, 12, 8, 6]
 * </pre>
 *
 * <h3>Intuition</h3>
 * {@code answer[i] = (product of everything LEFT of i) × (product of everything RIGHT of i)}.
 * Both can be computed with running products (prefix and suffix products).
 *
 * <h3>Algorithm (O(1) extra space)</h3>
 * <ol>
 *   <li>Pass 1 (left → right): store prefix product in {@code answer[i]} (product of nums[0..i-1]).</li>
 *   <li>Pass 2 (right → left): keep a running {@code suffix} product and multiply it into {@code answer[i]}.</li>
 * </ol>
 *
 * <h3>Dry run</h3>
 * <pre>
 * nums      =  1   2   3   4
 * prefix    =  1   1   2   6
 * suffix    = 24  12   4   1
 * answer    = 24  12   8   6
 * </pre>
 *
 * <h3>Complexity</h3>
 * Time O(n), extra space O(1) (output array is not counted).
 *
 * <h3>Edge cases</h3>
 * <ul>
 *   <li>One zero → only that index has a non-zero product.</li>
 *   <li>Two or more zeros → every answer is 0. The prefix/suffix approach handles zeros naturally.</li>
 * </ul>
 *
 * <h3>Why not division?</h3>
 * Division fails when there is a zero and is explicitly disallowed by the interviewer.
 *
 * <h3>Follow-ups</h3>
 * Overflow → use {@code long} or modular arithmetic.
 */
public class _01ProductOfArrayExceptSelf {

    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];
        }

        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= suffix;
            suffix *= nums[i];
        }
        return answer;
    }

    public static void main(String[] args) {
        Check.eq("basic", new int[]{24, 12, 8, 6}, productExceptSelf(new int[]{1, 2, 3, 4}));
        Check.eq("one zero", new int[]{0, 0, 9, 0, 0}, productExceptSelf(new int[]{-1, 1, 0, -3, 3}));
        Check.eq("two zeros", new int[]{0, 0, 0}, productExceptSelf(new int[]{0, 4, 0}));
    }
}
