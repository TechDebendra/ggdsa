package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Add Two Numbers (LeetCode 2) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Two non-empty linked lists represent non-negative integers with digits stored in
 * <b>reverse order</b> (least significant digit first). Return their sum as a linked list.
 *
 * <h3>Example</h3>
 * <pre>(2 → 4 → 3) + (5 → 6 → 4) = 7 → 0 → 8    // 342 + 465 = 807</pre>
 *
 * <h3>Intuition</h3>
 * Grade-school addition. Because digits are reversed, the heads are the units place — just walk
 * both lists together carrying the overflow.
 *
 * <h3>Algorithm</h3>
 * Dummy head; loop while {@code l1 != null || l2 != null || carry != 0}:
 * sum = carry + (l1 val) + (l2 val); append {@code sum % 10}; carry = {@code sum / 10}.
 * The {@code carry != 0} condition handles the final carry (e.g. 5 + 5 = 0 → 1).
 *
 * <h3>Complexity</h3>
 * Time O(max(m, n)), space O(1) extra (output list excluded).
 *
 * <h3>Follow-up — Add Two Numbers II (LC 445): digits in forward order</h3>
 * Push both lists onto stacks (or reverse them), add, and build the result by inserting at the head.
 * Implemented in {@link #addTwoNumbersForward(ListNode, ListNode)}.
 *
 * <h3>Why not convert to int/long?</h3>
 * Lists can have 100+ digits — overflow. (BigInteger would work but defeats the purpose.)
 */
public class _21AddTwoNumbers {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }
            tail.next = new ListNode(sum % 10);
            tail = tail.next;
            carry = sum / 10;
        }
        return dummy.next;
    }

    public static ListNode addTwoNumbersForward(ListNode l1, ListNode l2) {
        java.util.ArrayDeque<Integer> s1 = new java.util.ArrayDeque<>();
        java.util.ArrayDeque<Integer> s2 = new java.util.ArrayDeque<>();
        for (ListNode n = l1; n != null; n = n.next) s1.push(n.val);
        for (ListNode n = l2; n != null; n = n.next) s2.push(n.val);

        ListNode head = null;
        int carry = 0;
        while (!s1.isEmpty() || !s2.isEmpty() || carry != 0) {
            int sum = carry + (s1.isEmpty() ? 0 : s1.pop()) + (s2.isEmpty() ? 0 : s2.pop());
            ListNode node = new ListNode(sum % 10);
            node.next = head;
            head = node;
            carry = sum / 10;
        }
        return head;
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
        Check.eq("342+465", List.of(7, 0, 8), toList(addTwoNumbers(of(2, 4, 3), of(5, 6, 4))));
        Check.eq("carry chain", List.of(8, 9, 9, 9, 0, 0, 0, 1),
                toList(addTwoNumbers(of(9, 9, 9, 9, 9, 9, 9), of(9, 9, 9, 9))));
        Check.eq("zeros", List.of(0), toList(addTwoNumbers(of(0), of(0))));
        Check.eq("forward 7243+564", List.of(7, 8, 0, 7), toList(addTwoNumbersForward(of(7, 2, 4, 3), of(5, 6, 4))));
    }
}
