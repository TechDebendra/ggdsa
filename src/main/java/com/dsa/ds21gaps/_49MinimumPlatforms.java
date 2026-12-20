package com.dsa.ds21gaps;

import java.util.Arrays;

/**
 * <h2>Minimum Platforms (GFG) / Meeting Rooms II (LeetCode 253) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given arrival and departure times of trains, find the minimum number of platforms so that no train
 * waits. Same as: minimum meeting rooms for given intervals = maximum number of <b>overlapping</b>
 * intervals at any instant.
 *
 * <h3>Example</h3>
 * <pre>arr = [900, 940, 950, 1100, 1500, 1800]
 * dep = [910, 1200, 1120, 1130, 1900, 2000]  → 3</pre>
 *
 * <h3>Approach 1 — Sort both arrays + two pointers (sweep line, implemented)</h3>
 * Sort arrivals and departures independently (we only care about counts, not which train).
 * Walk in time order: if the next arrival is ≤ the next departure → a train arrives before one
 * leaves → platforms++; else a train leaves → platforms--. Track the max.
 * <p>Tie rule: GFG counts a train arriving at the same time another departs as needing a new platform
 * ({@code arr <= dep}). For meeting rooms [s, e) half-open intervals use {@code start < end}.
 * Time O(n log n), space O(1) extra.
 *
 * <h3>Approach 2 — Min-heap of end times (implemented as {@link #minMeetingRooms(int[][])})</h3>
 * Sort meetings by start; heap holds end times of ongoing meetings. If the earliest end ≤ the new
 * start, reuse that room (poll). Push the new end. Answer = max heap size.
 *
 * <h3>Approach 3 — Difference array</h3>
 * If times are bounded (e.g. 0..2359), +1 at arrival, −1 after departure, prefix-sum, take max. O(n + T).
 */
public class _49MinimumPlatforms {

    public static int findPlatforms(int[] arr, int[] dep) {
        int[] a = arr.clone(), d = dep.clone();
        Arrays.sort(a);
        Arrays.sort(d);
        int i = 0, j = 0, platforms = 0, max = 0;
        while (i < a.length) {
            if (a[i] <= d[j]) {
                platforms++;
                i++;
                max = Math.max(max, platforms);
            } else {
                platforms--;
                j++;
            }
        }
        return max;
    }

    public static int minMeetingRooms(int[][] intervals) {
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, (x, y) -> Integer.compare(x[0], y[0]));
        java.util.PriorityQueue<Integer> ends = new java.util.PriorityQueue<>();
        for (int[] m : sorted) {
            if (!ends.isEmpty() && ends.peek() <= m[0]) ends.poll();
            ends.offer(m[1]);
        }
        return ends.size();
    }

    public static void main(String[] args) {
        Check.eq("GFG", 3, findPlatforms(new int[]{900, 940, 950, 1100, 1500, 1800},
                new int[]{910, 1200, 1120, 1130, 1900, 2000}));
        Check.eq("same arrive/depart", 2, findPlatforms(new int[]{900, 1000}, new int[]{1000, 1100}));
        Check.eq("meeting rooms", 2, minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}}));
        Check.eq("back to back", 1, minMeetingRooms(new int[][]{{7, 10}, {2, 4}, {4, 7}}));
    }
}
