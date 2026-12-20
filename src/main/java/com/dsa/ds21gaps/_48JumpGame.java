package com.dsa.ds21gaps;

/**
 * <h2>Jump Game I / II (LeetCode 55 / 45) — 🔴 P0</h2>
 *
 * <h3>I — Can you reach the last index?</h3>
 * {@code nums[i]} = maximum jump length from i.
 * <p><b>Greedy:</b> track {@code farthest} reachable index. Scan i = 0..n−1; if {@code i > farthest}
 * we're stuck → false. Otherwise {@code farthest = max(farthest, i + nums[i])}.
 * Time O(n), space O(1). (DP is O(n²) — mention and reject.)
 *
 * <h3>II — Minimum number of jumps (reaching the end is guaranteed)</h3>
 * <b>Greedy as implicit BFS by levels:</b> indices reachable with j jumps form a contiguous range
 * [start, end]. While scanning that range, compute the farthest index reachable with j + 1 jumps.
 * When i reaches {@code currentEnd}, take a jump: {@code jumps++, currentEnd = farthest}.
 * Loop to n − 2 (no jump needed once you stand on the last index).
 * Time O(n), space O(1).
 *
 * <h3>Example</h3>
 * <pre>[2,3,1,1,4] → I: true, II: 2 (0 → 1 → 4)    [3,2,1,0,4] → I: false</pre>
 *
 * <h3>Related</h3>
 * Jump Game III (LC 1306, BFS/DFS), Video Stitching (LC 1024), Minimum Number of Taps (LC 1326) — same
 * interval-greedy as II.
 */
public class _48JumpGame {

    public static boolean canJump(int[] nums) {
        int farthest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > farthest) return false;
            farthest = Math.max(farthest, i + nums[i]);
        }
        return true;
    }

    public static int minJumps(int[] nums) {
        int jumps = 0, currentEnd = 0, farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        Check.eq("I true", true, canJump(new int[]{2, 3, 1, 1, 4}));
        Check.eq("I false", false, canJump(new int[]{3, 2, 1, 0, 4}));
        Check.eq("I single", true, canJump(new int[]{0}));
        Check.eq("II", 2, minJumps(new int[]{2, 3, 1, 1, 4}));
        Check.eq("II 2", 2, minJumps(new int[]{2, 3, 0, 1, 4}));
        Check.eq("II single", 0, minJumps(new int[]{0}));
    }
}
