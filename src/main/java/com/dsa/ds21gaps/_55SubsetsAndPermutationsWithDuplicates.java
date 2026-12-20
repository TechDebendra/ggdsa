package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <h2>Subsets II (LeetCode 90) and Permutations II (LeetCode 47) — duplicates in input — 🔴 P0</h2>
 *
 * <h3>Why duplicates matter</h3>
 * With input [1,2,2], plain subset/permutation generation produces repeated results
 * ([1,2] twice). Using a HashSet of results works but wastes exponential time generating duplicates.
 * The proper fix is to <b>sort</b> and <b>skip duplicate choices at the same recursion level</b>.
 *
 * <h3>Subsets II</h3>
 * Each recursion level decides "which element comes next" starting from {@code start}.
 * Skip {@code i > start && nums[i] == nums[i−1]} — choosing the second '2' as the next element at
 * this level would repeat the branch already explored with the first '2'.
 * <pre>[1,2,2] → [], [1], [1,2], [1,2,2], [2], [2,2]</pre>
 * Time O(n · 2^n), space O(n).
 *
 * <h3>Permutations II</h3>
 * Use a {@code used[]} array. Skip {@code nums[i]} if used, or if
 * {@code i > 0 && nums[i] == nums[i−1] && !used[i−1]}.
 * <p>Meaning: among identical values, always use them in left-to-right order. If the previous
 * identical value is <i>not</i> used, choosing this one now would start a branch identical to one
 * already explored.
 * <pre>[1,1,2] → [1,1,2], [1,2,1], [2,1,1]</pre>
 * Time O(n · n!), space O(n).
 *
 * <h3>Interview tip</h3>
 * Explain the "same level" duplicate rule with a small recursion tree drawing — interviewers look
 * for that understanding, not memorized conditions.
 */
public class _55SubsetsAndPermutationsWithDuplicates {

    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        List<List<Integer>> result = new ArrayList<>();
        subsets(a, 0, new ArrayList<>(), result);
        return result;
    }

    private static void subsets(int[] a, int start, List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path));
        for (int i = start; i < a.length; i++) {
            if (i > start && a[i] == a[i - 1]) continue;
            path.add(a[i]);
            subsets(a, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    public static List<List<Integer>> permuteUnique(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        List<List<Integer>> result = new ArrayList<>();
        permute(a, new boolean[a.length], new ArrayList<>(), result);
        return result;
    }

    private static void permute(int[] a, boolean[] used, List<Integer> path, List<List<Integer>> result) {
        if (path.size() == a.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < a.length; i++) {
            if (used[i]) continue;
            if (i > 0 && a[i] == a[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            path.add(a[i]);
            permute(a, used, path, result);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        Check.eq("subsets II",
                List.of(List.of(), List.of(1), List.of(1, 2), List.of(1, 2, 2), List.of(2), List.of(2, 2)),
                subsetsWithDup(new int[]{1, 2, 2}));
        Check.eq("permutations II", List.of(List.of(1, 1, 2), List.of(1, 2, 1), List.of(2, 1, 1)),
                permuteUnique(new int[]{1, 1, 2}));
        Check.eq("permutations distinct count", 6, permuteUnique(new int[]{1, 2, 3}).size());
        Check.eq("all same", List.of(List.of(), List.of(3), List.of(3, 3)), subsetsWithDup(new int[]{3, 3}));
    }
}
