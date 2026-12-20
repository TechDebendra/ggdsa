package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Reorder List (LeetCode 143) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Reorder {@code L0 → L1 → … → Ln-1 → Ln} into {@code L0 → Ln → L1 → Ln-1 → L2 → Ln-2 → …}
 * in place (change links, not values).
 *
 * <h3>Example</h3>
 * <pre>1 → 2 → 3 → 4 → 5  ⇒  1 → 5 → 2 → 4 → 3</pre>
 *
 * <h3>Intuition — combines three classic primitives</h3>
 * <ol>
 *   <li><b>Find middle</b> (slow/fast pointers).</li>
 *   <li><b>Reverse</b> the second half.</li>
 *   <li><b>Merge alternately</b> (weave) the first half with the reversed second half.</li>
 * </ol>
 * This is why interviewers love it: it tests three building blocks in one question.
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(1). (Using a stack/array of nodes is O(n) space — acceptable as a first answer.)
 */
public class _24ReorderList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static void reorderList(ListNode head) {
        if (head == null || head.next == null) return;

        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode second = reverse(slow.next);
        slow.next = null;

        ListNode first = head;
        while (second != null) {
            ListNode firstNext = first.next, secondNext = second.next;
            first.next = second;
            second.next = firstNext;
            first = firstNext;
            second = secondNext;
        }
    }

    private static ListNode reverse(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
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
        ListNode a = of(1, 2, 3, 4);
        reorderList(a);
        Check.eq("even", List.of(1, 4, 2, 3), toList(a));

        ListNode b = of(1, 2, 3, 4, 5);
        reorderList(b);
        Check.eq("odd", List.of(1, 5, 2, 4, 3), toList(b));

        ListNode c = of(1, 2);
        reorderList(c);
        Check.eq("two", List.of(1, 2), toList(c));
    }
}
