package com.dsa.ds21gaps;

/**
 * <h2>Capacity To Ship Packages Within D Days (LeetCode 1011) — 🟠 P1 (Binary Search on Answer)</h2>
 *
 * <h3>Problem</h3>
 * Packages with {@code weights[i]} must be shipped <b>in order</b> within {@code days} days.
 * Each day the ship carries consecutive packages whose total weight ≤ capacity.
 * Return the minimum capacity that allows shipping within {@code days}.
 *
 * <h3>Example</h3>
 * <pre>weights = [1..10], days = 5 → 15  ([1-5],[6,7],[8],[9],[10])</pre>
 *
 * <h3>Binary Search on Answer — the pattern</h3>
 * Use it when:
 * <ol>
 *   <li>The answer lies in a known numeric range, and</li>
 *   <li>A feasibility function {@code canDo(x)} is <b>monotonic</b>: if x works, every larger x works.</li>
 * </ol>
 * Then binary search for the smallest x where {@code canDo(x)} is true.
 * Same pattern: Koko Eating Bananas (ds5searching._17), Allocate Pages (ds5searching._16),
 * Split Array Largest Sum (LC 410), Aggressive Cows (_09, maximizing version).
 *
 * <h3>Range</h3>
 * <ul>
 *   <li>low = max(weights) — must carry the heaviest package.</li>
 *   <li>high = sum(weights) — ship everything in one day.</li>
 * </ul>
 *
 * <h3>Feasibility (greedy)</h3>
 * Fill the current day until the next package would exceed capacity, then start a new day.
 *
 * <h3>Complexity</h3>
 * Time O(n · log(sum − max)), space O(1).
 */
public class _08CapacityToShipPackages {

    public static int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0;
        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (daysNeeded(weights, mid) <= days) high = mid;
            else low = mid + 1;
        }
        return low;
    }

    private static int daysNeeded(int[] weights, int capacity) {
        int days = 1, load = 0;
        for (int w : weights) {
            if (load + w > capacity) {
                days++;
                load = 0;
            }
            load += w;
        }
        return days;
    }

    public static void main(String[] args) {
        Check.eq("1..10 in 5 days", 15, shipWithinDays(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5));
        Check.eq("3 days", 6, shipWithinDays(new int[]{3, 2, 2, 4, 1, 4}, 3));
        Check.eq("4 days", 3, shipWithinDays(new int[]{1, 2, 3, 1, 1}, 4));
    }
}
