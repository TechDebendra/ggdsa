package com.dsa.ds21gaps;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * <h2>Asteroid Collision (LeetCode 735) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Each integer is an asteroid: |value| = size, sign = direction (+ right, − left). All move at the
 * same speed. When two meet, the smaller explodes; equal sizes both explode. Return the final state.
 *
 * <h3>Example</h3>
 * <pre>[5,10,-5] → [5,10]   [8,-8] → []   [10,2,-5] → [10]   [-2,-1,1,2] → [-2,-1,1,2]</pre>
 *
 * <h3>Key insight</h3>
 * A collision happens <b>only</b> when a right-mover (+) is followed by a left-mover (−).
 * A left-mover before a right-mover separates forever. So process left to right with a stack of
 * survivors; a new negative asteroid fights the positive tops of the stack.
 *
 * <h3>Algorithm</h3>
 * For each asteroid a:
 * <ul>
 *   <li>While a &lt; 0 and stack top &gt; 0:
 *     <ul>
 *       <li>top &lt; |a|: pop top, continue fighting.</li>
 *       <li>top == |a|: pop top, a destroyed, stop.</li>
 *       <li>top &gt; |a|: a destroyed, stop.</li>
 *     </ul></li>
 *   <li>If a survived, push it.</li>
 * </ul>
 *
 * <h3>Complexity</h3>
 * Time O(n) (each asteroid pushed/popped once), space O(n).
 */
public class _28AsteroidCollision {

    public static int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int a : asteroids) {
            boolean alive = true;
            while (alive && a < 0 && !stack.isEmpty() && stack.peek() > 0) {
                int top = stack.peek();
                if (top < -a) {
                    stack.pop();
                } else if (top == -a) {
                    stack.pop();
                    alive = false;
                } else {
                    alive = false;
                }
            }
            if (alive) stack.push(a);
        }
        int[] result = new int[stack.size()];
        for (int i = result.length - 1; i >= 0; i--) result[i] = stack.pop();
        return result;
    }

    public static void main(String[] args) {
        Check.eq("5,10,-5", new int[]{5, 10}, asteroidCollision(new int[]{5, 10, -5}));
        Check.eq("8,-8", new int[]{}, asteroidCollision(new int[]{8, -8}));
        Check.eq("10,2,-5", new int[]{10}, asteroidCollision(new int[]{10, 2, -5}));
        Check.eq("no collisions", new int[]{-2, -1, 1, 2}, asteroidCollision(new int[]{-2, -1, 1, 2}));
        Check.eq("big left mover", new int[]{-10}, asteroidCollision(new int[]{1, 2, 3, -10}));
    }
}
