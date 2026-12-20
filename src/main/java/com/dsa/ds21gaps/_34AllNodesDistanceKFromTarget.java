package com.dsa.ds21gaps;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * <h2>All Nodes Distance K in Binary Tree (LeetCode 863) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given the root, a <b>target node</b>, and k, return values of all nodes exactly k edges away from
 * the target — in any direction (down into its subtree, or up through ancestors and into siblings).
 *
 * <h3>Why the existing ds14tree._01NodeAtDistanceK is not enough</h3>
 * That one finds nodes k levels below the <b>root</b> only. Here distances can go <b>upward</b>,
 * and a tree node has no parent pointer.
 *
 * <h3>Approach — Treat the tree as an undirected graph</h3>
 * <ol>
 *   <li>DFS once to build a {@code parent} map (child → parent).</li>
 *   <li>BFS from target over three neighbours: left, right, parent. Track visited.</li>
 *   <li>After k levels, the queue holds the answer.</li>
 * </ol>
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(n).
 *
 * <h3>Alternative</h3>
 * Pure DFS returning the distance from the target to each ancestor, then searching the other
 * subtree for distance k − d − 1. O(n), O(h), but harder to get right under pressure.
 *
 * <h3>Same technique ("tree → graph with parent pointers")</h3>
 * Minimum time to burn a binary tree (GFG), Amount of Time for Binary Tree to Be Infected (LC 2385).
 */
public class _34AllNodesDistanceKFromTarget {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        buildParents(root, null, parent);

        Queue<TreeNode> queue = new ArrayDeque<>();
        Set<TreeNode> visited = new HashSet<>();
        queue.offer(target);
        visited.add(target);

        for (int dist = 0; dist < k && !queue.isEmpty(); dist++) {
            for (int size = queue.size(); size > 0; size--) {
                TreeNode cur = queue.poll();
                for (TreeNode next : new TreeNode[]{cur.left, cur.right, parent.get(cur)}) {
                    if (next != null && visited.add(next)) queue.offer(next);
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        for (TreeNode n : queue) result.add(n.val);
        result.sort(null);
        return result;
    }

    private static void buildParents(TreeNode node, TreeNode par, Map<TreeNode, TreeNode> parent) {
        if (node == null) return;
        if (par != null) parent.put(node, par);
        buildParents(node.left, node, parent);
        buildParents(node.right, node, parent);
    }

    private static TreeNode find(TreeNode root, int val) {
        if (root == null || root.val == val) return root;
        TreeNode l = find(root.left, val);
        return l != null ? l : find(root.right, val);
    }

    static TreeNode build(Integer... vals) {
        if (vals.length == 0 || vals[0] == null) return null;
        TreeNode root = new TreeNode(vals[0]);
        Queue<TreeNode> q = new ArrayDeque<>();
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
        TreeNode root = build(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        Check.eq("target 5, k 2", List.of(1, 4, 7), distanceK(root, find(root, 5), 2));
        Check.eq("k 0", List.of(5), distanceK(root, find(root, 5), 0));
        Check.eq("target leaf 7, k 3", List.of(3, 6), distanceK(root, find(root, 7), 3));
        Check.eq("too far", List.of(), distanceK(root, find(root, 3), 10));
    }
}
