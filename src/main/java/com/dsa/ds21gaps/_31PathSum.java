package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <h2>Path Sum I / II / III (LeetCode 112 / 113 / 437) — 🔴 P0</h2>
 *
 * <h3>I — Does a root-to-leaf path sum to target?</h3>
 * Subtract node value as you go down; at a <b>leaf</b> check if the remainder is 0.
 * Note the leaf check — a node with one child is not a leaf.
 * Time O(n), space O(h).
 *
 * <h3>II — Return all root-to-leaf paths with the target sum</h3>
 * DFS + <b>backtracking</b>: add node to the current path, recurse, then remove it.
 * Copy the path into the result only at a matching leaf.
 * Time O(n²) worst (copying paths of length O(n) for O(n) leaves), space O(h).
 *
 * <h3>III — Count paths (any start, any end, going downward) with the target sum</h3>
 * <b>Prefix sum + HashMap</b> (same idea as Subarray Sum Equals K, LC 560, applied on the root-to-node path):
 * at each node, {@code currSum − target} seen earlier on the current path ⇒ a valid path ends here.
 * Add currSum to the map before recursing and remove it afterwards (backtrack), so only ancestors count.
 * Time O(n), space O(h). Use {@code long} for sums to avoid overflow.
 */
public class _31PathSum {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean hasPathSum(TreeNode root, int target) {
        if (root == null) return false;
        int remaining = target - root.val;
        if (root.left == null && root.right == null) return remaining == 0;
        return hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining);
    }

    public static List<List<Integer>> pathSum(TreeNode root, int target) {
        List<List<Integer>> result = new ArrayList<>();
        collect(root, target, new ArrayList<>(), result);
        return result;
    }

    private static void collect(TreeNode node, int remaining, List<Integer> path, List<List<Integer>> result) {
        if (node == null) return;
        path.add(node.val);
        remaining -= node.val;
        if (node.left == null && node.right == null && remaining == 0) {
            result.add(new ArrayList<>(path));
        } else {
            collect(node.left, remaining, path, result);
            collect(node.right, remaining, path, result);
        }
        path.remove(path.size() - 1);
    }

    public static int pathSumAnyStart(TreeNode root, int target) {
        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1);
        return count(root, 0L, target, prefixCount);
    }

    private static int count(TreeNode node, long currSum, int target, Map<Long, Integer> prefixCount) {
        if (node == null) return 0;
        currSum += node.val;
        int paths = prefixCount.getOrDefault(currSum - target, 0);
        prefixCount.merge(currSum, 1, Integer::sum);
        paths += count(node.left, currSum, target, prefixCount);
        paths += count(node.right, currSum, target, prefixCount);
        prefixCount.merge(currSum, -1, Integer::sum);
        return paths;
    }

    static TreeNode build(Integer... vals) {
        if (vals.length == 0 || vals[0] == null) return null;
        TreeNode root = new TreeNode(vals[0]);
        java.util.Queue<TreeNode> q = new java.util.ArrayDeque<>();
        q.offer(root);
        int i = 1;
        while (!q.isEmpty() && i < vals.length) {
            TreeNode cur = q.poll();
            if (i < vals.length && vals[i] != null) q.offer(cur.left = new TreeNode(vals[i]));
            i++;
            if (i < vals.length && vals[i] != null) q.offer(cur.right = new TreeNode(vals[i]));
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        TreeNode t = build(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1);
        Check.eq("I true", true, hasPathSum(t, 22));
        Check.eq("I false", false, hasPathSum(build(1, 2, 3), 5));
        Check.eq("I non-leaf", false, hasPathSum(build(1, 2), 1));
        Check.eq("II", List.of(List.of(5, 4, 11, 2), List.of(5, 8, 4, 5)), pathSum(t, 22));
        Check.eq("III", 3, pathSumAnyStart(build(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1), 8));
    }
}
