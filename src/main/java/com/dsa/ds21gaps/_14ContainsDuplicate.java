package com.dsa.ds21gaps;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * <h2>Contains Duplicate I / II / III (LeetCode 217 / 219 / 220) — 🟠 P1</h2>
 *
 * <h3>I — any duplicate?</h3>
 * Add to a HashSet; if {@code add} returns false, a duplicate exists.
 * Time O(n), space O(n). (Sorting alternative: O(n log n), O(1) extra.)
 *
 * <h3>II — duplicate within distance k? ({@code nums[i] == nums[j]} and {@code |i − j| ≤ k})</h3>
 * <b>Sliding window of size k</b> stored in a HashSet: before adding index i, remove nums[i-k-1].
 * Alternatively, map value → last index and check {@code i − last ≤ k}.
 * Time O(n), space O(min(n, k)).
 *
 * <h3>III — nearby almost duplicate ({@code |i − j| ≤ k} and {@code |nums[i] − nums[j]| ≤ t})</h3>
 * Keep a window of size k in a {@link TreeSet}; for each x, check {@code ceiling(x − t) <= x + t}.
 * Time O(n log k). (Bucket approach gives O(n).)
 *
 * <h3>Interview tip</h3>
 * These three are a classic "escalation" sequence — the interviewer adds one constraint at a time
 * to see whether you can move from HashSet → sliding window → ordered set.
 */
public class _14ContainsDuplicate {

    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) return true;
        }
        return false;
    }

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> lastIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer prev = lastIndex.put(nums[i], i);
            if (prev != null && i - prev <= k) return true;
        }
        return false;
    }

    public static boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {
        TreeSet<Long> window = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            long x = nums[i];
            Long candidate = window.ceiling(x - t);
            if (candidate != null && candidate <= x + t) return true;
            window.add(x);
            if (window.size() > k) window.remove((long) nums[i - k]);
        }
        return false;
    }

    public static void main(String[] args) {
        Check.eq("I true", true, containsDuplicate(new int[]{1, 2, 3, 1}));
        Check.eq("I false", false, containsDuplicate(new int[]{1, 2, 3, 4}));
        Check.eq("II true", true, containsNearbyDuplicate(new int[]{1, 0, 1, 1}, 1));
        Check.eq("II false", false, containsNearbyDuplicate(new int[]{1, 2, 3, 1, 2, 3}, 2));
        Check.eq("III true", true, containsNearbyAlmostDuplicate(new int[]{1, 2, 3, 1}, 3, 0));
        Check.eq("III false", false, containsNearbyAlmostDuplicate(new int[]{1, 5, 9, 1, 5, 9}, 2, 3));
    }
}
