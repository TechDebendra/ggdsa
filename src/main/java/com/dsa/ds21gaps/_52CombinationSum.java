package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <h2>Combination Sum I / II (LeetCode 39 / 40) — 🔴 P0</h2>
 *
 * <h3>I — distinct candidates, each usable unlimited times</h3>
 * Return all unique combinations summing to target.
 * <pre>candidates = [2,3,6,7], target = 7 → [[2,2,3],[7]]</pre>
 *
 * <h3>II — candidates may contain duplicates, each used at most once</h3>
 * <pre>candidates = [10,1,2,7,6,1,5], target = 8 → [[1,1,6],[1,2,5],[1,7],[2,6]]</pre>
 *
 * <h3>Backtracking template</h3>
 * <pre>
 * backtrack(start, remaining, path):
 *     if remaining == 0: record copy of path
 *     for i in start..n-1:
 *         if candidates[i] &gt; remaining: break          // pruning (array is sorted)
 *         [II only] if i &gt; start and c[i] == c[i-1]: continue   // skip duplicate at same depth
 *         path.add(c[i])
 *         backtrack(I: i  /  II: i + 1, remaining - c[i], path)
 *         path.removeLast()
 * </pre>
 *
 * <h3>The two crucial details</h3>
 * <ul>
 *   <li><b>{@code start} index</b> prevents permutations of the same combination ([2,3] vs [3,2]).
 *       Recursing with {@code i} allows reuse (I); {@code i + 1} forbids it (II).</li>
 *   <li><b>{@code i > start} duplicate skip</b> (II): at the same tree level choose a value only once,
 *       but deeper levels may still use the duplicate (hence [1,1,6] is allowed).</li>
 * </ul>
 *
 * <h3>Complexity</h3>
 * I: O(N^(T/M + 1)) where T = target, M = min candidate (exponential). II: O(2^n · n).
 * Space O(T/M) recursion depth.
 *
 * <h3>Family</h3>
 * Combination Sum III (LC 216), Subsets II, Permutations II ({@link _55SubsetsAndPermutationsWithDuplicates}).
 * Counting only (not listing) → DP coin change.
 */
public class _52CombinationSum {

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        int[] c = candidates.clone();
        Arrays.sort(c);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(c, 0, target, new ArrayList<>(), result, true);
        return result;
    }

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int[] c = candidates.clone();
        Arrays.sort(c);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(c, 0, target, new ArrayList<>(), result, false);
        return result;
    }

    private static void backtrack(int[] c, int start, int remaining, List<Integer> path,
                                  List<List<Integer>> result, boolean reuse) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < c.length; i++) {
            if (c[i] > remaining) break;
            if (!reuse && i > start && c[i] == c[i - 1]) continue;
            path.add(c[i]);
            backtrack(c, reuse ? i : i + 1, remaining - c[i], path, result, reuse);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        Check.eq("I", List.of(List.of(2, 2, 3), List.of(7)), combinationSum(new int[]{2, 3, 6, 7}, 7));
        Check.eq("I 2", List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5)),
                combinationSum(new int[]{2, 3, 5}, 8));
        Check.eq("I none", List.of(), combinationSum(new int[]{2}, 1));
        Check.eq("II", List.of(List.of(1, 1, 6), List.of(1, 2, 5), List.of(1, 7), List.of(2, 6)),
                combinationSum2(new int[]{10, 1, 2, 7, 6, 1, 5}, 8));
        Check.eq("II dups", List.of(List.of(1, 2, 2), List.of(5)), combinationSum2(new int[]{2, 5, 2, 1, 2}, 5));
    }
}
