package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Boundary Traversal of Binary Tree (GFG / LeetCode 545) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Return the boundary of a binary tree <b>anti-clockwise</b> starting from the root:
 * root → left boundary (top-down, excluding leaves) → all leaves (left to right) →
 * right boundary (bottom-up, excluding leaves). No node is repeated.
 *
 * <h3>Example</h3>
 * <pre>
 *            1
 *          /   \
 *         2     3
 *        / \   / \
 *       4   5 6   7
 *          / \
 *         8   9           → [1, 2, 4, 8, 9, 6, 7, 3]
 * </pre>
 *
 * <h3>Algorithm — three separate passes</h3>
 * <ol>
 *   <li><b>Root</b>: add it (unless it's a leaf; then it's added in the leaves pass — or just return [root]).</li>
 *   <li><b>Left boundary</b>: start at root.left; at each node, if not a leaf add it; go left if
 *       possible, otherwise right.</li>
 *   <li><b>Leaves</b>: any DFS (preorder) adding nodes with no children.</li>
 *   <li><b>Right boundary</b>: start at root.right; same as left but prefer right; collect into a
 *       temporary list and add it <b>reversed</b> (bottom-up).</li>
 * </ol>
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(h) (+ O(h) for the temporary right list).
 *
 * <h3>Common bugs</h3>
 * Double-counting leaves that are also boundary nodes; forgetting the "go right if no left child"
 * rule for the left boundary; forgetting to reverse the right boundary.
 */
public class _32BoundaryTraversal {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static List<Integer> boundary(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        if (isLeaf(root)) {
            result.add(root.val);
            return result;
        }
        result.add(root.val);

        for (TreeNode cur = root.left; cur != null; cur = (cur.left != null) ? cur.left : cur.right) {
            if (!isLeaf(cur)) result.add(cur.val);
        }

        addLeaves(root, result);

        List<Integer> right = new ArrayList<>();
        for (TreeNode cur = root.right; cur != null; cur = (cur.right != null) ? cur.right : cur.left) {
            if (!isLeaf(cur)) right.add(cur.val);
        }
        for (int i = right.size() - 1; i >= 0; i--) result.add(right.get(i));
        return result;
    }

    private static void addLeaves(TreeNode node, List<Integer> out) {
        if (node == null) return;
        if (isLeaf(node)) {
            out.add(node.val);
            return;
        }
        addLeaves(node.left, out);
        addLeaves(node.right, out);
    }

    private static boolean isLeaf(TreeNode n) {
        return n.left == null && n.right == null;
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
        Check.eq("full", List.of(1, 2, 4, 8, 9, 6, 7, 3),
                boundary(build(1, 2, 3, 4, 5, 6, 7, null, null, 8, 9)));
        Check.eq("no left subtree", List.of(1, 3, 4, 2), boundary(build(1, null, 2, 3, 4)));
        Check.eq("single", List.of(1), boundary(build(1)));
    }
}
