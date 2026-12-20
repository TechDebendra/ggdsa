package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <h2>Longest Increasing Subsequence in O(n log n) (LeetCode 300) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Length of the longest strictly increasing subsequence.
 * <pre>[10,9,2,5,3,7,101,18] → 4  (e.g. 2,3,7,18)</pre>
 *
 * <h3>O(n²) DP (exists in ds20dynamicprograming._09)</h3>
 * {@code dp[i] = 1 + max(dp[j])} for j &lt; i with nums[j] &lt; nums[i]. Interviewers then ask: "can you do better?"
 *
 * <h3>O(n log n) — Patience sorting / "tails" array</h3>
 * {@code tails[len − 1]} = the <b>smallest possible tail</b> of any increasing subsequence of length len.
 * {@code tails} is always sorted, so for each x binary-search the first element ≥ x:
 * <ul>
 *   <li>none found → append x (extends the longest subsequence).</li>
 *   <li>found at index p → replace tails[p] with x (a smaller tail is better for future extensions).</li>
 * </ul>
 * Answer = tails.size().
 * <p><b>Important:</b> tails is <i>not</i> the LIS itself, only its length is correct. To reconstruct,
 * store for each element the index of its predecessor (implemented in {@link #lisSequence(int[])}).
 *
 * <h3>Dry run</h3>
 * <pre>
 * x=10 → [10]       x=9 → [9]        x=2 → [2]       x=5 → [2,5]
 * x=3  → [2,3]      x=7 → [2,3,7]    x=101 → [2,3,7,101]   x=18 → [2,3,7,18]  ⇒ 4
 * </pre>
 *
 * <h3>Variants</h3>
 * <ul>
 *   <li>Non-decreasing: search first element <b>&gt;</b> x (upper bound).</li>
 *   <li>Russian Doll Envelopes (LC 354): sort by width asc, height <b>desc</b>, then LIS on heights.</li>
 *   <li>Number of LIS (LC 673): O(n²) DP with counts.</li>
 * </ul>
 *
 * <h3>Complexity</h3>
 * Time O(n log n), space O(n).
 */
public class _67LongestIncreasingSubsequenceNLogN {

    public static int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int x : nums) {
            int lo = 0, hi = size;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (tails[mid] < x) lo = mid + 1;
                else hi = mid;
            }
            tails[lo] = x;
            if (lo == size) size++;
        }
        return size;
    }

    /** Reconstructs one LIS using predecessor links. */
    public static List<Integer> lisSequence(int[] nums) {
        int n = nums.length;
        int[] tailIdx = new int[n];
        int[] prev = new int[n];
        int size = 0;
        for (int i = 0; i < n; i++) {
            int lo = 0, hi = size;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (nums[tailIdx[mid]] < nums[i]) lo = mid + 1;
                else hi = mid;
            }
            prev[i] = lo > 0 ? tailIdx[lo - 1] : -1;
            tailIdx[lo] = i;
            if (lo == size) size++;
        }
        List<Integer> seq = new ArrayList<>();
        for (int i = size == 0 ? -1 : tailIdx[size - 1]; i != -1; i = prev[i]) seq.add(nums[i]);
        Collections.reverse(seq);
        return seq;
    }

    public static void main(String[] args) {
        Check.eq("classic", 4, lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
        Check.eq("with dups", 4, lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}));
        Check.eq("all equal", 1, lengthOfLIS(new int[]{7, 7, 7, 7}));
        Check.eq("empty", 0, lengthOfLIS(new int[]{}));
        Check.eq("sequence", List.of(2, 3, 7, 18), lisSequence(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
    }
}
