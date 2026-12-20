package com.dsa.ds21gaps;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * <h2>Same Tree (LeetCode 100) and Symmetric Tree (LeetCode 101) — 🟠 P1</h2>
 *
 * <h3>Same Tree</h3>
 * Two trees are the same if they are structurally identical and corresponding nodes have equal
 * values. Recurse: both null → true; one null → false; values differ → false;
 * else compare left-left and right-right.
 *
 * <h3>Symmetric Tree</h3>
 * A tree is symmetric if its left subtree is a <b>mirror</b> of its right subtree.
 * {@code isMirror(a, b)} = same values and {@code isMirror(a.left, b.right) && isMirror(a.right, b.left)}.
 * The only difference from Same Tree is the <b>crossed</b> children.
 *
 * <h3>Iterative symmetric</h3>
 * Queue/stack of pairs: push (left, right); pop a pair, compare, then push (a.left, b.right) and
 * (a.right, b.left). Avoids stack overflow on very deep trees.
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(h) recursion (O(n) worst for skewed trees).
 *
 * <h3>Related</h3>
 * Invert Binary Tree (LC 226), Subtree of Another Tree ({@link _33SubtreeOfAnotherTree}),
 * Flip Equivalent Binary Trees (LC 951).
 */
public class _30SameAndSymmetricTree {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) return p == q;
        return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    public static boolean isSymmetric(TreeNode root) {
        return root == null || isMirror(root.left, root.right);
    }

    private static boolean isMirror(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.val == b.val && isMirror(a.left, b.right) && isMirror(a.right, b.left);
    }

    public static boolean isSymmetricIterative(TreeNode root) {
        if (root == null) return true;
        Deque<TreeNode[]> stack = new ArrayDeque<>();
        stack.push(new TreeNode[]{root.left, root.right});
        while (!stack.isEmpty()) {
            TreeNode[] pair = stack.pop();
            TreeNode a = pair[0], b = pair[1];
            if (a == null && b == null) continue;
            if (a == null || b == null || a.val != b.val) return false;
            stack.push(new TreeNode[]{a.left, b.right});
            stack.push(new TreeNode[]{a.right, b.left});
        }
        return true;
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
        Check.eq("same", true, isSameTree(build(1, 2, 3), build(1, 2, 3)));
        Check.eq("different shape", false, isSameTree(build(1, 2), build(1, null, 2)));
        Check.eq("symmetric", true, isSymmetric(build(1, 2, 2, 3, 4, 4, 3)));
        Check.eq("not symmetric", false, isSymmetric(build(1, 2, 2, null, 3, null, 3)));
        Check.eq("iterative symmetric", true, isSymmetricIterative(build(1, 2, 2, 3, 4, 4, 3)));
        Check.eq("iterative not symmetric", false, isSymmetricIterative(build(1, 2, 2, null, 3, null, 3)));
    }
}
