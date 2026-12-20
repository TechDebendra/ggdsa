package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Insert Interval (LeetCode 57) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given a list of <b>non-overlapping</b> intervals sorted by start, insert {@code newInterval}
 * and merge if necessary. Return the resulting sorted, non-overlapping list.
 *
 * <h3>Example</h3>
 * <pre>
 * intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
 * result    = [[1,2],[3,10],[12,16]]
 * </pre>
 *
 * <h3>Intuition — three phases in a single pass</h3>
 * <ol>
 *   <li><b>Before:</b> intervals ending before newInterval starts ({@code end < newStart}) → copy as is.</li>
 *   <li><b>Overlap:</b> intervals with {@code start <= newEnd} → merge into newInterval
 *       (newStart = min, newEnd = max).</li>
 *   <li><b>After:</b> remaining intervals → copy as is.</li>
 * </ol>
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(n) for output. (Re-sorting + merge would be O(n log n) — unnecessary because the input is sorted.)
 *
 * <h3>Related</h3>
 * Merge Intervals (ds6sorting._20), Non-overlapping Intervals (LC 435), Meeting Rooms II (LC 253).
 */
public class _10InsertInterval {

    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0, n = intervals.length;
        int start = newInterval[0], end = newInterval[1];

        while (i < n && intervals[i][1] < start) {
            result.add(intervals[i++]);
        }
        while (i < n && intervals[i][0] <= end) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        result.add(new int[]{start, end});
        while (i < n) {
            result.add(intervals[i++]);
        }
        return result.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        Check.eq("merge many",
                new int[][]{{1, 2}, {3, 10}, {12, 16}},
                insert(new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[]{4, 8}));
        Check.eq("simple", new int[][]{{1, 5}, {6, 9}}, insert(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5}));
        Check.eq("empty", new int[][]{{5, 7}}, insert(new int[][]{}, new int[]{5, 7}));
        Check.eq("at end", new int[][]{{1, 2}, {3, 4}}, insert(new int[][]{{1, 2}}, new int[]{3, 4}));
    }
}
