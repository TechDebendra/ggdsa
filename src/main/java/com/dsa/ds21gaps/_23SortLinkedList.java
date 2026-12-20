package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Sort Linked List (LeetCode 148) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Sort a linked list in O(n log n) time (follow-up: O(1) extra space).
 *
 * <h3>Example</h3>
 * <pre>4 → 2 → 1 → 3  ⇒  1 → 2 → 3 → 4</pre>
 *
 * <h3>Why Merge Sort (not Quick Sort)?</h3>
 * <ul>
 *   <li>Linked lists have no random access — quick sort's partition and pivot selection are awkward,
 *       and its worst case is O(n²).</li>
 *   <li>Merging two sorted lists needs <b>no extra array</b> — just relink pointers.</li>
 *   <li>Merge sort is stable.</li>
 * </ul>
 *
 * <h3>Algorithm (top-down)</h3>
 * <ol>
 *   <li>Base: 0 or 1 node → return.</li>
 *   <li>Find the middle with slow/fast pointers (fast starts at {@code head.next} so that for
 *       2 nodes the split is 1 + 1 — otherwise infinite recursion).</li>
 *   <li>Cut: {@code mid.next = null}.</li>
 *   <li>Recursively sort both halves and merge.</li>
 * </ol>
 *
 * <h3>Complexity</h3>
 * Top-down: time O(n log n), space O(log n) recursion stack.
 * Bottom-up iterative merge sort ({@link #sortListBottomUp(ListNode)}): O(n log n), <b>O(1)</b> space.
 */
public class _23SortLinkedList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode right = slow.next;
        slow.next = null;
        return merge(sortList(head), sortList(right));
    }

    /** Bottom-up: merge runs of size 1, 2, 4, … in place. O(1) extra space. */
    public static ListNode sortListBottomUp(ListNode head) {
        int length = 0;
        for (ListNode n = head; n != null; n = n.next) length++;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        for (int size = 1; size < length; size *= 2) {
            ListNode prev = dummy, curr = dummy.next;
            while (curr != null) {
                ListNode left = curr;
                ListNode right = split(left, size);
                curr = split(right, size);
                prev.next = merge(left, right);
                while (prev.next != null) prev = prev.next;
            }
        }
        return dummy.next;
    }

    /** Cuts the list after {@code size} nodes and returns the head of the remainder. */
    private static ListNode split(ListNode head, int size) {
        for (int i = 1; head != null && i < size; i++) head = head.next;
        if (head == null) return null;
        ListNode rest = head.next;
        head.next = null;
        return rest;
    }

    private static ListNode merge(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (a != null && b != null) {
            if (a.val <= b.val) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;
        return dummy.next;
    }

    static ListNode of(int... vals) {
        ListNode dummy = new ListNode(0), t = dummy;
        for (int v : vals) {
            t.next = new ListNode(v);
            t = t.next;
        }
        return dummy.next;
    }

    static List<Integer> toList(ListNode head) {
        List<Integer> out = new ArrayList<>();
        for (; head != null; head = head.next) out.add(head.val);
        return out;
    }

    public static void main(String[] args) {
        Check.eq("top-down", List.of(1, 2, 3, 4), toList(sortList(of(4, 2, 1, 3))));
        Check.eq("bottom-up", List.of(-1, 0, 3, 4, 5), toList(sortListBottomUp(of(-1, 5, 3, 4, 0))));
        Check.eq("empty", List.of(), toList(sortList(null)));
        Check.eq("duplicates", List.of(1, 1, 2, 2, 3), toList(sortListBottomUp(of(2, 1, 3, 1, 2))));
    }
}
