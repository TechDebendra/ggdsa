package com.dsa.ds21gaps;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * <h2>Implement Queue using Stacks (LeetCode 232) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Implement a FIFO queue ({@code push, pop, peek, empty}) using only two LIFO stacks.
 *
 * <h3>Intuition — amortized transfer</h3>
 * <ul>
 *   <li>{@code in} stack receives every push.</li>
 *   <li>{@code out} stack serves pop/peek. When {@code out} is empty, pour <b>all</b> of {@code in}
 *       into it — this reverses the order, so the oldest element is on top.</li>
 * </ul>
 *
 * <h3>Amortized analysis</h3>
 * Each element is pushed to {@code in} once, moved to {@code out} once, and popped once → 3 operations
 * per element. A single pop can cost O(n), but n operations cost O(n) total → <b>O(1) amortized</b>.
 *
 * <h3>Common mistake</h3>
 * Transferring back and forth on every operation (O(n) per op), or transferring when {@code out}
 * is not empty (breaks FIFO order).
 *
 * <h3>Reverse problem</h3>
 * Stack using Queues (LC 225): on push, enqueue then rotate the queue size−1 times → push O(n), pop O(1).
 * Implemented in {@link StackUsingQueue}.
 */
public class _26QueueUsingStacks {

    private final Deque<Integer> in = new ArrayDeque<>();
    private final Deque<Integer> out = new ArrayDeque<>();

    public void push(int x) {
        in.push(x);
    }

    public int pop() {
        shift();
        return out.pop();
    }

    public int peek() {
        shift();
        return out.peek();
    }

    public boolean empty() {
        return in.isEmpty() && out.isEmpty();
    }

    private void shift() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) out.push(in.pop());
        }
    }

    /** LeetCode 225 — Stack using a single queue. */
    static class StackUsingQueue {
        private final java.util.Queue<Integer> q = new java.util.ArrayDeque<>();

        void push(int x) {
            q.offer(x);
            for (int i = 0; i < q.size() - 1; i++) q.offer(q.poll());
        }

        int pop() {
            return q.poll();
        }

        int top() {
            return q.peek();
        }
    }

    public static void main(String[] args) {
        _26QueueUsingStacks q = new _26QueueUsingStacks();
        q.push(1);
        q.push(2);
        Check.eq("peek", 1, q.peek());
        Check.eq("pop", 1, q.pop());
        q.push(3);
        Check.eq("pop after push", 2, q.pop());
        Check.eq("pop last", 3, q.pop());
        Check.eq("empty", true, q.empty());

        StackUsingQueue s = new StackUsingQueue();
        s.push(1);
        s.push(2);
        s.push(3);
        Check.eq("stack top", 3, s.top());
        Check.eq("stack pop", 3, s.pop());
        Check.eq("stack pop 2", 2, s.pop());
    }
}
