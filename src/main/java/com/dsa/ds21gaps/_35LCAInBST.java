package com.dsa.ds21gaps;

/**
 * <h2>Lowest Common Ancestor in a BST (LeetCode 235) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given a BST and two nodes p and q, return their lowest common ancestor (the deepest node having
 * both as descendants; a node is a descendant of itself).
 *
 * <h3>Intuition — use the BST ordering</h3>
 * Starting at the root:
 * <ul>
 *   <li>both p and q &lt; node → LCA is in the left subtree.</li>
 *   <li>both p and q &gt; node → LCA is in the right subtree.</li>
 *   <li>otherwise they <b>split</b> here (or one equals node) → node is the LCA.</li>
 * </ul>
 *
 * <h3>Complexity</h3>
 * Time O(h) (O(log n) balanced, O(n) skewed), space O(1) iterative.
 *
 * <h3>Contrast with Binary Tree LCA (LC 236)</h3>
 * General binary trees have no ordering, so we must search both subtrees: O(n) time, O(h) space.
 * Interviewers often ask both back-to-back to see if you exploit the BST property.
 */
public class _35LCAInBST {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, int p, int q) {
        TreeNode node = root;
        while (node != null) {
            if (p < node.val && q < node.val) {
                node = node.left;
            } else if (p > node.val && q > node.val) {
                node = node.right;
            } else {
                return node;
            }
        }
        return null;
    }

    static TreeNode insert(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);
        if (val < root.val) root.left = insert(root.left, val);
        else root.right = insert(root.right, val);
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = null;
        for (int v : new int[]{6, 2, 8, 0, 4, 7, 9, 3, 5}) root = insert(root, v);
        Check.eq("split at root", 6, lowestCommonAncestor(root, 2, 8).val);
        Check.eq("ancestor is one node", 2, lowestCommonAncestor(root, 2, 4).val);
        Check.eq("deep", 4, lowestCommonAncestor(root, 3, 5).val);
    }
}
