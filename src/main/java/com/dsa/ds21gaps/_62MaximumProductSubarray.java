package com.dsa.ds21gaps;

/**
 * <h2>Maximum Product Subarray (LeetCode 152) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Find the contiguous subarray with the largest product.
 * <pre>[2,3,-2,4] → 6     [-2,0,-1] → 0     [-2,3,-4] → 24</pre>
 *
 * <h3>Why Kadane alone fails</h3>
 * A negative number turns the <b>smallest</b> (most negative) product into the largest. So at each index
 * we must track both the maximum and minimum product of a subarray ending here.
 *
 * <h3>Recurrence</h3>
 * <pre>
 * candidates = { x, maxEnd · x, minEnd · x }
 * maxEnd = max(candidates),  minEnd = min(candidates),  answer = max(answer, maxEnd)
 * </pre>
 * Starting fresh at x handles zeros (product resets).
 *
 * <h3>Alternative — prefix and suffix products</h3>
 * Max of all prefix products and suffix products, resetting to 1 after zeros. Works because with an
 * even number of negatives the whole segment is best; with an odd number, drop everything up to the
 * first or after the last negative.
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(1).
 */
public class _62MaximumProductSubarray {

    public static int maxProduct(int[] nums) {
        int maxEnd = nums[0], minEnd = nums[0], best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            int a = maxEnd * x, b = minEnd * x;
            maxEnd = Math.max(x, Math.max(a, b));
            minEnd = Math.min(x, Math.min(a, b));
            best = Math.max(best, maxEnd);
        }
        return best;
    }

    public static int maxProductPrefixSuffix(int[] nums) {
        int n = nums.length, prefix = 1, suffix = 1, best = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            prefix = (prefix == 0 ? 1 : prefix) * nums[i];
            suffix = (suffix == 0 ? 1 : suffix) * nums[n - 1 - i];
            best = Math.max(best, Math.max(prefix, suffix));
        }
        return best;
    }

    public static void main(String[] args) {
        Check.eq("classic", 6, maxProduct(new int[]{2, 3, -2, 4}));
        Check.eq("zero", 0, maxProduct(new int[]{-2, 0, -1}));
        Check.eq("two negatives", 24, maxProduct(new int[]{-2, 3, -4}));
        Check.eq("single negative", -2, maxProduct(new int[]{-2}));
        Check.eq("prefix/suffix", 24, maxProductPrefixSuffix(new int[]{-2, 3, -4}));
        Check.eq("prefix/suffix zero", 0, maxProductPrefixSuffix(new int[]{-2, 0, -1}));
    }
}
