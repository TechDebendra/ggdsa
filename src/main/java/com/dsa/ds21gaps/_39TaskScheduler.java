package com.dsa.ds21gaps;

/**
 * <h2>Task Scheduler (LeetCode 621) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Tasks are letters A–Z, each taking one unit of time. The same task must be separated by at least
 * {@code n} units (CPU may idle). Return the minimum total time to finish all tasks.
 *
 * <h3>Example</h3>
 * <pre>tasks = [A,A,A,B,B,B], n = 2 → 8   (A B idle A B idle A B)</pre>
 *
 * <h3>Approach 1 — Math / greedy (implemented, O(n))</h3>
 * Let {@code maxFreq} = highest task frequency and {@code countMax} = number of tasks having it.
 * Lay out the most frequent task as frames:
 * <pre>
 * A _ _ | A _ _ | A          → (maxFreq − 1) frames of size (n + 1), plus a last row of countMax tasks
 * </pre>
 * {@code slots = (maxFreq − 1) · (n + 1) + countMax}. Other tasks fill idle gaps. If there are more tasks
 * than slots, no idle time is needed → answer = tasks.length.
 * <b>Answer = max(tasks.length, slots).</b>
 *
 * <h3>Approach 2 — Max-Heap + cooldown queue (implemented; simulation)</h3>
 * Each time unit, run the most frequent available task; put it in a cooldown queue with the time it
 * becomes available again. Time O(T · log 26). This generalizes to variants that need the actual
 * schedule (e.g. Reorganize String LC 767, Rearrange String k Distance Apart LC 358).
 *
 * <h3>Complexity</h3>
 * Math: O(T) time, O(1) space (26 counters).
 */
public class _39TaskScheduler {

    public static int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        int maxFreq = 0;
        for (char t : tasks) maxFreq = Math.max(maxFreq, ++freq[t - 'A']);
        int countMax = 0;
        for (int f : freq) if (f == maxFreq) countMax++;
        int slots = (maxFreq - 1) * (n + 1) + countMax;
        return Math.max(tasks.length, slots);
    }

    public static int leastIntervalSimulation(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char t : tasks) freq[t - 'A']++;
        java.util.PriorityQueue<Integer> maxHeap = new java.util.PriorityQueue<>(java.util.Collections.reverseOrder());
        for (int f : freq) if (f > 0) maxHeap.offer(f);

        java.util.ArrayDeque<int[]> cooldown = new java.util.ArrayDeque<>(); // {remaining, availableAt}
        int time = 0;
        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {
            time++;
            if (!maxHeap.isEmpty()) {
                int remaining = maxHeap.poll() - 1;
                if (remaining > 0) cooldown.offer(new int[]{remaining, time + n});
            }
            if (!cooldown.isEmpty() && cooldown.peek()[1] == time) {
                maxHeap.offer(cooldown.poll()[0]);
            }
        }
        return time;
    }

    public static void main(String[] args) {
        char[] t1 = "AAABBB".toCharArray();
        Check.eq("n=2", 8, leastInterval(t1, 2));
        Check.eq("n=0", 6, leastInterval(t1, 0));
        char[] t2 = "AAAAAABCDEFG".toCharArray();
        Check.eq("one dominant", 16, leastInterval(t2, 2));
        Check.eq("no idle needed", 6, leastInterval("ABCABC".toCharArray(), 2));
        Check.eq("simulation n=2", 8, leastIntervalSimulation(t1, 2));
        Check.eq("simulation dominant", 16, leastIntervalSimulation(t2, 2));
    }
}
