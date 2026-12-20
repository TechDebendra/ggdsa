package com.dsa.ds21gaps;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * <h2>Daily Temperatures (LeetCode 739) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * For each day, return how many days you must wait until a warmer temperature (0 if never).
 *
 * <h3>Example</h3>
 * <pre>[73,74,75,71,69,72,76,73] → [1,1,4,2,1,1,0,0]</pre>
 *
 * <h3>Pattern — Monotonic Stack (Next Greater Element variant)</h3>
 * Keep a stack of <b>indices</b> whose temperatures are strictly decreasing from bottom to top
 * (days still waiting for a warmer day). For each new day i, while the top day is colder than
 * temps[i], pop it and set {@code answer[top] = i − top}. Then push i.
 *
 * <h3>Why store indices, not values?</h3>
 * The answer is a distance (index difference); the value is retrievable from the index.
 *
 * <h3>Complexity</h3>
 * Time O(n) — each index is pushed and popped at most once. Space O(n).
 *
 * <h3>Same pattern</h3>
 * Next Greater Element I/II (ds11stack), Stock Span, Largest Rectangle in Histogram,
 * Trapping Rain Water (stack approach), Sum of Subarray Minimums (LC 907).
 */
public class _27DailyTemperatures {

    public static int[] dailyTemperatures(int[] temps) {
        int[] answer = new int[temps.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < temps.length; i++) {
            while (!stack.isEmpty() && temps[stack.peek()] < temps[i]) {
                int prev = stack.pop();
                answer[prev] = i - prev;
            }
            stack.push(i);
        }
        return answer;
    }

    public static void main(String[] args) {
        Check.eq("classic", new int[]{1, 1, 4, 2, 1, 1, 0, 0},
                dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73}));
        Check.eq("increasing", new int[]{1, 1, 1, 0}, dailyTemperatures(new int[]{30, 40, 50, 60}));
        Check.eq("equal temps", new int[]{0, 0, 0}, dailyTemperatures(new int[]{30, 30, 30}));
    }
}
