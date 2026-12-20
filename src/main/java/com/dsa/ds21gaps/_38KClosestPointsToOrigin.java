package com.dsa.ds21gaps;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * <h2>K Closest Points to Origin (LeetCode 973) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given points (x, y), return the k closest to (0, 0) by Euclidean distance (any order).
 *
 * <h3>Trick — skip the square root</h3>
 * sqrt is monotonic, so compare squared distances {@code x² + y²}. Faster, and no floating-point error.
 *
 * <h3>Approach 1 — Max-Heap of size k (implemented)</h3>
 * Push each point into a max-heap by distance; when size &gt; k, pop the farthest. The heap keeps the
 * k closest. Time O(n log k), space O(k). Works well for <b>streaming</b> input.
 *
 * <h3>Approach 2 — Quickselect (implemented)</h3>
 * Partition around a random pivot distance until the pivot lands at index k−1 (or k).
 * Average O(n), worst O(n²); modifies input; not suited to streams.
 *
 * <h3>Approach 3 — Sort</h3>
 * O(n log n). Simplest; mention it first and then optimize.
 *
 * <h3>Pattern "K-th smallest/largest"</h3>
 * k smallest → <b>max</b>-heap of size k. k largest → <b>min</b>-heap of size k. (Counter-intuitive — say why:
 * the heap root is the element to evict.)
 */
public class _38KClosestPointsToOrigin {

    public static int[][] kClosestHeap(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(dist(b), dist(a)));
        for (int[] p : points) {
            maxHeap.offer(p);
            if (maxHeap.size() > k) maxHeap.poll();
        }
        return maxHeap.toArray(new int[0][]);
    }

    public static int[][] kClosestQuickselect(int[][] points, int k) {
        int lo = 0, hi = points.length - 1;
        java.util.Random rnd = new java.util.Random(42);
        while (lo < hi) {
            int pivotIdx = lo + rnd.nextInt(hi - lo + 1);
            int p = partition(points, lo, hi, pivotIdx);
            if (p == k - 1) break;
            if (p < k - 1) lo = p + 1;
            else hi = p - 1;
        }
        return Arrays.copyOf(points, k);
    }

    /** Lomuto partition: elements with smaller distance than the pivot end up on its left. */
    private static int partition(int[][] pts, int lo, int hi, int pivotIdx) {
        int pivotDist = dist(pts[pivotIdx]);
        swap(pts, pivotIdx, hi);
        int store = lo;
        for (int i = lo; i < hi; i++) {
            if (dist(pts[i]) < pivotDist) swap(pts, i, store++);
        }
        swap(pts, store, hi);
        return store;
    }

    private static void swap(int[][] a, int i, int j) {
        int[] t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    private static int dist(int[] p) {
        return p[0] * p[0] + p[1] * p[1];
    }

    private static int[][] sorted(int[][] pts) {
        int[][] c = pts.clone();
        Arrays.sort(c, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        return c;
    }

    public static void main(String[] args) {
        Check.eq("heap", new int[][]{{-2, 2}}, kClosestHeap(new int[][]{{1, 3}, {-2, 2}}, 1));
        Check.eq("heap k=2", new int[][]{{-2, 4}, {3, 3}},
                sorted(kClosestHeap(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2)));
        Check.eq("quickselect k=2", new int[][]{{-2, 4}, {3, 3}},
                sorted(kClosestQuickselect(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2)));
        Check.eq("quickselect k=n", new int[][]{{0, 1}, {1, 0}},
                sorted(kClosestQuickselect(new int[][]{{1, 0}, {0, 1}}, 2)));
    }
}
