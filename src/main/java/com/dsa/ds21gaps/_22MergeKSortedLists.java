package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/**
 * <h2>Merge K Sorted Lists (LeetCode 23) — 🔴 P0 (Hard)</h2>
 *
 * <h3>Problem</h3>
 * Merge k sorted linked lists into one sorted list.
 *
 * <h3>Example</h3>
 * <pre>[1→4→5, 1→3→4, 2→6] → 1→1→2→3→4→4→5→6</pre>
 *
 * <h3>Approach 1 — Min-Heap (implemented)</h3>
 * Put the head of each list into a min-heap keyed by value. Repeatedly poll the smallest node,
 * append it, and push its {@code next}. The heap never holds more than k nodes.
 * Time O(N log k) where N = total nodes; space O(k).
 *
 * <h3>Approach 2 — Divide and Conquer (implemented)</h3>
 * Pair up lists and merge them like merge sort: k → k/2 → k/4 … → 1. Each level touches all N
 * nodes and there are log k levels. Time O(N log k), space O(1) extra (iterative merge) or O(log k)
 * recursion.
 *
 * <h3>Naive approach (mention, then reject)</h3>
 * Merge lists one by one into an accumulator: O(N · k) because early nodes are re-scanned k times.
 *
 * <h3>Real-world connection</h3>
 * External sort / k-way merge of sorted SSTables in LSM-tree databases (Cassandra, RocksDB),
 * merging sorted log shards.
 */
public class _22MergeKSortedLists {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode mergeKListsHeap(ListNode[] lists) {
        PriorityQueue<ListNode> heap = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        for (ListNode head : lists) {
            if (head != null) heap.offer(head);
        }
        ListNode dummy = new ListNode(0), tail = dummy;
        while (!heap.isEmpty()) {
            ListNode min = heap.poll();
            tail.next = min;
            tail = min;
            if (min.next != null) heap.offer(min.next);
        }
        return dummy.next;
    }

    public static ListNode mergeKListsDivideConquer(ListNode[] lists) {
        if (lists.length == 0) return null;
        int interval = 1;
        while (interval < lists.length) {
            for (int i = 0; i + interval < lists.length; i += interval * 2) {
                lists[i] = mergeTwo(lists[i], lists[i + interval]);
            }
            interval *= 2;
        }
        return lists[0];
    }

    static ListNode mergeTwo(ListNode a, ListNode b) {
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
        List<Integer> expected = List.of(1, 1, 2, 3, 4, 4, 5, 6);
        Check.eq("heap", expected,
                toList(mergeKListsHeap(new ListNode[]{of(1, 4, 5), of(1, 3, 4), of(2, 6)})));
        Check.eq("divide & conquer", expected,
                toList(mergeKListsDivideConquer(new ListNode[]{of(1, 4, 5), of(1, 3, 4), of(2, 6)})));
        Check.eq("empty array", List.of(), toList(mergeKListsHeap(new ListNode[]{})));
        Check.eq("null lists", List.of(), toList(mergeKListsDivideConquer(new ListNode[]{null, null})));
    }
}
