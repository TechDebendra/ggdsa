package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Convert Sorted Array to Height-Balanced BST (LeetCode 108) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Given a sorted array, build a height-balanced BST (depths of the two subtrees of every node
 * differ by at most 1).
 *
 * <h3>Intuition — divide and conquer</h3>
 * The middle element becomes the root; the left half forms the left subtree and the right half the
 * right subtree. Since halves differ in size by at most 1, the tree is balanced, and the in-order
 * traversal equals the sorted array, so it's a valid BST.
 *
 * <h3>Mid calculation</h3>
 * {@code mid = lo + (hi − lo) / 2} avoids integer overflow (same as binary search).
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(log n) recursion.
 *
 * <h3>Follow-ups</h3>
 * <ul>
 *   <li>Sorted <b>linked list</b> → BST (LC 109): slow/fast to find mid — O(n log n); or
 *       simulate in-order with a moving pointer — O(n).</li>
 *   <li>Balance an existing BST (LC 1382): in-order to array, then this algorithm.</li>
 * </ul>
 */
public class _36SortedArrayToBST {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private static TreeNode build(int[] nums, int lo, int hi) {
        if (lo > hi) return null;
        int mid = lo + (hi - lo) / 2;
        TreeNode node = new TreeNode(nums[mid]);
        node.left = build(nums, lo, mid - 1);
        node.right = build(nums, mid + 1, hi);
        return node;
    }

    static int height(TreeNode n) {
        return n == null ? 0 : 1 + Math.max(height(n.left), height(n.right));
    }

    static boolean isBalanced(TreeNode n) {
        return n == null || (Math.abs(height(n.left) - height(n.right)) <= 1
                && isBalanced(n.left) && isBalanced(n.right));
    }

    static void inorder(TreeNode n, List<Integer> out) {
        if (n == null) return;
        inorder(n.left, out);
        out.add(n.val);
        inorder(n.right, out);
    }

    public static void main(String[] args) {
        TreeNode root = sortedArrayToBST(new int[]{-10, -3, 0, 5, 9});
        List<Integer> in = new ArrayList<>();
        inorder(root, in);
        Check.eq("in-order is sorted", List.of(-10, -3, 0, 5, 9), in);
        Check.eq("balanced", true, isBalanced(root));
        Check.eq("height of 7 nodes", 3, height(sortedArrayToBST(new int[]{1, 2, 3, 4, 5, 6, 7})));
        Check.eq("empty", null, sortedArrayToBST(new int[]{}));
    }
}
