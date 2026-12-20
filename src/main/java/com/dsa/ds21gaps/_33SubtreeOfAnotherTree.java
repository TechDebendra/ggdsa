package com.dsa.ds21gaps;

/**
 * <h2>Subtree of Another Tree (LeetCode 572) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Return true if {@code subRoot} is identical to some subtree of {@code root} — a node in root
 * together with <b>all</b> its descendants.
 *
 * <h3>Approach 1 — Check every node with isSameTree (implemented)</h3>
 * For each node of root, test {@code isSameTree(node, subRoot)}.
 * Time O(m · n) worst, space O(h). Fine for interviews; mention the optimization.
 *
 * <h3>Approach 2 — Serialization + string matching (implemented)</h3>
 * Serialize both trees in preorder with null markers and value delimiters, e.g. {@code ^3,^4,#,#,...}.
 * subRoot is a subtree ⇔ its serialization is a substring of root's. With KMP
 * ({@link _15KMPPatternSearch}) this is O(m + n).
 * <p><b>Pitfall:</b> without a leading delimiter, value "2" would falsely match inside "12";
 * without null markers, different shapes can produce the same string.
 *
 * <h3>Approach 3 — Merkle hashing</h3>
 * Hash each subtree as hash(left, val, right); compare hashes (verify on collision). O(m + n).
 */
public class _33SubtreeOfAnotherTree {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null) return true;
        if (root == null) return false;
        return isSame(root, subRoot) || isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private static boolean isSame(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.val == b.val && isSame(a.left, b.left) && isSame(a.right, b.right);
    }

    public static boolean isSubtreeBySerialization(TreeNode root, TreeNode subRoot) {
        String big = serialize(root, new StringBuilder()).toString();
        String small = serialize(subRoot, new StringBuilder()).toString();
        return !_15KMPPatternSearch.search(big, small).isEmpty();
    }

    private static StringBuilder serialize(TreeNode node, StringBuilder sb) {
        if (node == null) return sb.append(",#");
        sb.append(",^").append(node.val);
        serialize(node.left, sb);
        return serialize(node.right, sb);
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
        TreeNode root = build(3, 4, 5, 1, 2);
        TreeNode sub = build(4, 1, 2);
        TreeNode root2 = build(3, 4, 5, 1, 2, null, null, null, null, 0);
        Check.eq("brute true", true, isSubtree(root, sub));
        Check.eq("brute false (extra descendant)", false, isSubtree(root2, sub));
        Check.eq("serialization true", true, isSubtreeBySerialization(root, sub));
        Check.eq("serialization false", false, isSubtreeBySerialization(root2, sub));
        Check.eq("12 vs 2 pitfall", false, isSubtreeBySerialization(build(12), build(2)));
    }
}
