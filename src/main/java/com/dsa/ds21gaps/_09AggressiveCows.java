package com.dsa.ds21gaps;

import java.util.Arrays;

/**
 * <h2>Aggressive Cows (SPOJ / GFG; LC 1552 "Magnetic Force Between Two Balls") — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Given stall positions and {@code k} cows, place the cows in stalls so that the <b>minimum</b>
 * distance between any two cows is as <b>large</b> as possible. Return that largest minimum distance.
 *
 * <h3>Example</h3>
 * <pre>stalls = [1,2,4,8,9], k = 3 → 3 (cows at 1, 4, 8 or 1, 4, 9)</pre>
 *
 * <h3>Binary Search on Answer (maximize the minimum)</h3>
 * If cows can be placed with minimum gap d, they can be placed with any gap &lt; d (monotonic).
 * So binary search for the <b>largest</b> feasible d.
 * <ul>
 *   <li>Range: low = 1, high = max − min position.</li>
 *   <li>Feasibility (greedy): sort; place first cow in first stall; place next cow in the first stall
 *       at distance ≥ d from the last placed cow. Feasible if count ≥ k.</li>
 * </ul>
 *
 * <h3>Contrast with {@link _08CapacityToShipPackages}</h3>
 * There we <b>minimize the maximum</b> (smallest feasible). Here we <b>maximize the minimum</b>
 * (largest feasible). Template differs only in which side moves on success.
 *
 * <h3>Complexity</h3>
 * Time O(n log n + n log(range)), space O(1) besides sorting.
 */
public class _09AggressiveCows {

    public static int largestMinDistance(int[] stalls, int k) {
        int[] s = stalls.clone();
        Arrays.sort(s);
        int low = 1, high = s[s.length - 1] - s[0], answer = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canPlace(s, k, mid)) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return answer;
    }

    private static boolean canPlace(int[] stalls, int k, int minGap) {
        int count = 1, last = stalls[0];
        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - last >= minGap) {
                count++;
                last = stalls[i];
                if (count >= k) return true;
            }
        }
        return count >= k;
    }

    public static void main(String[] args) {
        Check.eq("classic", 3, largestMinDistance(new int[]{1, 2, 4, 8, 9}, 3));
        Check.eq("two cows", 8, largestMinDistance(new int[]{9, 1, 4, 2, 8}, 2));
        Check.eq("all stalls", 1, largestMinDistance(new int[]{1, 2, 3}, 3));
    }
}
