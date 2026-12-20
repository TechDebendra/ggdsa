package com.dsa.ds21gaps;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * <h2>BST Iterator (LeetCode 173) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Implement an iterator over a BST returning values in ascending (in-order) order:
 * {@code next()} and {@code hasNext()} in <b>O(1) average time</b> and <b>O(h) memory</b>.
 *
 * <h3>Why not flatten into a list?</h3>
 * Works (O(1) next) but uses O(n) memory, violating the requirement. It also does all the work
 * up-front, even if the caller only reads a few items (not lazy).
 *
 * <h3>Approach — controlled iterative in-order traversal</h3>
 * The stack holds the "left spine" still to be visited.
 * <ul>
 *   <li>Constructor: push root and all its left descendants.</li>
 *   <li>{@code next()}: pop node (the smallest unvisited), then push the left spine of
 *       {@code node.right}. Return node.val.</li>
 *   <li>{@code hasNext()}: stack not empty.</li>
 * </ul>
 *
 * <h3>Amortized O(1)</h3>
 * Each node is pushed and popped exactly once over the full iteration → n operations for n calls.
 * A single call can cost O(h).
 *
 * <h3>Follow-ups</h3>
 * <ul>
 *   <li>Two Sum in BST (LC 653): one ascending + one descending iterator → two-pointer in O(h) space.</li>
 *   <li>Kth Smallest in BST (LC 230): call next() k times.</li>
 *   <li>Morris traversal gives O(1) memory but temporarily mutates the tree.</li>
 * </ul>
 */
public class _37BSTIterator {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private final Deque<TreeNode> stack = new ArrayDeque<>();

    public _37BSTIterator(TreeNode root) {
        pushLeft(root);
    }

    public int next() {
        TreeNode node = stack.pop();
        pushLeft(node.right);
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    private void pushLeft(TreeNode node) {
        for (; node != null; node = node.left) stack.push(node);
    }

    static TreeNode insert(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);
        if (val < root.val) root.left = insert(root.left, val);
        else root.right = insert(root.right, val);
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = null;
        for (int v : new int[]{7, 3, 15, 9, 20}) root = insert(root, v);
        _37BSTIterator it = new _37BSTIterator(root);
        List<Integer> out = new ArrayList<>();
        while (it.hasNext()) out.add(it.next());
        Check.eq("ascending", List.of(3, 7, 9, 15, 20), out);
        Check.eq("empty tree", false, new _37BSTIterator(null).hasNext());
    }
}
