package com.dsa.ds21gaps;

/**
 * <h2>Container With Most Water (LeetCode 11) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given {@code height[i]} = height of a vertical line at x = i, choose two lines that together
 * with the x-axis form a container holding the most water. Return the maximum area.
 * <pre>area(i, j) = min(height[i], height[j]) × (j − i)</pre>
 *
 * <h3>Example</h3>
 * <pre>height = [1,8,6,2,5,4,8,3,7] → 49 (lines at index 1 and 8: min(8,7) × 7)</pre>
 *
 * <h3>Intuition — Two Pointers</h3>
 * Start with the widest container (left = 0, right = n-1). Area is limited by the <b>shorter</b> line.
 * Moving the taller line inward can never increase the area (width shrinks, height is still capped
 * by the shorter line). So the only chance to improve is to move the <b>shorter</b> line.
 *
 * <h3>Proof sketch</h3>
 * If {@code height[l] < height[r]}, every container (l, k) for k &lt; r has width smaller and height ≤ height[l],
 * so it is no better than (l, r). Therefore index l can be safely discarded.
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(1). (Brute force checks all pairs in O(n²).)
 *
 * <h3>Difference from Trapping Rain Water</h3>
 * Here only two lines matter and bars in between don't occupy volume; in Trapping Rain Water
 * every bar holds water above it.
 */
public class _02ContainerWithMostWater {

    public static int maxArea(int[] height) {
        int left = 0, right = height.length - 1, best = 0;
        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            best = Math.max(best, area);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        Check.eq("classic", 49, maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        Check.eq("two lines", 1, maxArea(new int[]{1, 1}));
        Check.eq("decreasing", 6, maxArea(new int[]{5, 4, 3, 2, 1}));
    }
}
