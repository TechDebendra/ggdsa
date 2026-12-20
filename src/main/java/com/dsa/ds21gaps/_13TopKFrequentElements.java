package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * <h2>Top K Frequent Elements (LeetCode 347) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Return the {@code k} most frequent elements of {@code nums}. Answer is guaranteed unique.
 * Must be better than O(n log n).
 *
 * <h3>Example</h3>
 * <pre>nums = [1,1,1,2,2,3], k = 2 → [1,2]</pre>
 *
 * <h3>Approach 1 — HashMap + Min-Heap of size k</h3>
 * Count frequencies, push (value, freq) into a min-heap ordered by freq, pop when size &gt; k.
 * The heap keeps the k largest frequencies.
 * Time O(n log k), space O(n).
 *
 * <h3>Approach 2 — Bucket Sort (optimal)</h3>
 * Frequencies are in [1, n]. Create buckets where {@code bucket[f]} = values with frequency f.
 * Walk buckets from n down to 1 collecting values until k are collected.
 * Time O(n), space O(n).
 *
 * <h3>Approach 3 — Quickselect on unique values</h3>
 * Average O(n), worst O(n²).
 *
 * <h3>Follow-ups</h3>
 * <ul>
 *   <li>Top K Frequent Words (LC 692): tie-break lexicographically → comparator on (freq, word).</li>
 *   <li>Streaming data → Count-Min Sketch + heap (approximate heavy hitters).</li>
 * </ul>
 */
public class _13TopKFrequentElements {

    public static int[] topKWithHeap(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
                new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            minHeap.offer(e);
            if (minHeap.size() > k) minHeap.poll();
        }
        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) result[i] = minHeap.poll().getKey();
        return result;
    }

    @SuppressWarnings("unchecked")
    public static int[] topKWithBuckets(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            int f = e.getValue();
            if (buckets[f] == null) buckets[f] = new ArrayList<>();
            buckets[f].add(e.getKey());
        }

        int[] result = new int[k];
        int idx = 0;
        for (int f = buckets.length - 1; f > 0 && idx < k; f--) {
            if (buckets[f] == null) continue;
            for (int v : buckets[f]) {
                if (idx == k) break;
                result[idx++] = v;
            }
        }
        return result;
    }

    private static int[] sorted(int[] a) {
        int[] c = a.clone();
        Arrays.sort(c);
        return c;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3};
        Check.eq("heap", new int[]{1, 2}, sorted(topKWithHeap(nums, 2)));
        Check.eq("buckets", new int[]{1, 2}, sorted(topKWithBuckets(nums, 2)));
        Check.eq("single", new int[]{1}, topKWithBuckets(new int[]{1}, 1));
        Check.eq("negatives", new int[]{-1, 2}, sorted(topKWithHeap(new int[]{4, 1, -1, 2, -1, 2, 3}, 2)));
    }
}
