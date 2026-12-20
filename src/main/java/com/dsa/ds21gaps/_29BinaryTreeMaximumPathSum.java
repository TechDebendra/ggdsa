package com.dsa.ds21gaps;

/**
 * <h2>Binary Tree Maximum Path Sum (LeetCode 124) — 🔴 P0 (Hard)</h2>
 *
 * <h3>Problem</h3>
 * A path is any sequence of nodes connected by edges (each node at most once); it need not pass
 * through the root. Return the maximum sum of node values over all non-empty paths.
 * Values may be negative.
 *
 * <h3>Example</h3>
 * <pre>
 *       -10
 *       /  \
 *      9    20
 *          /  \
 *         15   7        → 42  (15 → 20 → 7)
 * </pre>
 *
 * <h3>Key insight — two different quantities per node</h3>
 * <ul>
 *   <li><b>gain(node)</b> — value returned to the parent: the best "single-arm" downward path
 *       starting at node = {@code node.val + max(0, gain(left), gain(right))}.
 *       Only one side can be extended upward (otherwise it's not a path).</li>
 *   <li><b>path through node</b> — candidate for the global answer, using <i>both</i> arms:
 *       {@code node.val + max(0, gain(left)) + max(0, gain(right))}.</li>
 * </ul>
 * Clamp negative gains to 0 — "don't take that branch".
 *
 * <h3>Same template ("return one thing, record another")</h3>
 * Diameter of Binary Tree (ds14tree), Longest Univalue Path (LC 687), Binary Tree Cameras (LC 968).
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(h) recursion.
 *
 * <h3>Edge case</h3>
 * All negative values → answer is the largest single node (so initialize best to MIN_VALUE, not 0).
 */
public class _29BinaryTreeMaximumPathSum {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private static int best;

    public static int maxPathSum(TreeNode root) {
        best = Integer.MIN_VALUE;
        gain(root);
        return best;
    }

    private static int gain(TreeNode node) {
        if (node == null) return 0;
        int left = Math.max(0, gain(node.left));
        int right = Math.max(0, gain(node.right));
        best = Math.max(best, node.val + left + right);
        return node.val + Math.max(left, right);
    }

    /** Builds a tree from a level-order array where {@code null} marks a missing child. */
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
        Check.eq("classic", 42, maxPathSum(build(-10, 9, 20, null, null, 15, 7)));
        Check.eq("small", 6, maxPathSum(build(1, 2, 3)));
        Check.eq("all negative", -3, maxPathSum(build(-3)));
        Check.eq("negatives skip", -1, maxPathSum(build(-2, -1)));
    }
}
