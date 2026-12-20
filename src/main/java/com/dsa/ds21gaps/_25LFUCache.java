package com.dsa.ds21gaps;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/**
 * <h2>LFU Cache (LeetCode 460) — 🔴 P0 (Hard, LLD favourite)</h2>
 *
 * <h3>Problem</h3>
 * Design a Least-Frequently-Used cache with {@code get(key)} and {@code put(key, value)} in
 * <b>O(1)</b> average time. When capacity is reached, evict the key with the lowest use count;
 * break ties by evicting the <b>least recently used</b> among them.
 *
 * <h3>LRU vs LFU</h3>
 * <ul>
 *   <li><b>LRU</b> (ds5hashing/linked list LRU): evict the key unused for the longest time.
 *       HashMap + doubly linked list.</li>
 *   <li><b>LFU</b>: evict the key used the fewest times. Better for stable "hot" items; but a key
 *       that was hot long ago can linger (cache pollution) — production caches (Caffeine's W-TinyLFU)
 *       add frequency decay/aging.</li>
 * </ul>
 *
 * <h3>Data structures (all O(1))</h3>
 * <ul>
 *   <li>{@code values: key → value}</li>
 *   <li>{@code counts: key → frequency}</li>
 *   <li>{@code buckets: frequency → LinkedHashSet of keys} — insertion-ordered set, so the first
 *       element is the LRU key within that frequency.</li>
 *   <li>{@code minFreq} — the smallest frequency currently present.</li>
 * </ul>
 *
 * <h3>Operations</h3>
 * <ul>
 *   <li><b>touch(key)</b>: move key from bucket f to bucket f+1. If bucket f became empty and
 *       f == minFreq, then minFreq++.</li>
 *   <li><b>get</b>: if absent → −1; else touch and return value.</li>
 *   <li><b>put</b> existing key: update value, touch.</li>
 *   <li><b>put</b> new key: if full, evict first key of {@code buckets[minFreq]}; insert with freq 1;
 *       set {@code minFreq = 1} (a new key always has the lowest frequency).</li>
 * </ul>
 *
 * <h3>Complexity</h3>
 * O(1) average for both operations; O(capacity) space.
 *
 * <h3>Thread-safety follow-up</h3>
 * Wrap operations with a {@code ReentrantLock} (simple), or stripe locks per segment. In production,
 * prefer Caffeine instead of hand-rolled caches.
 */
public class _25LFUCache {

    private final int capacity;
    private final Map<Integer, Integer> values = new HashMap<>();
    private final Map<Integer, Integer> counts = new HashMap<>();
    private final Map<Integer, LinkedHashSet<Integer>> buckets = new HashMap<>();
    private int minFreq = 0;

    public _25LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!values.containsKey(key)) return -1;
        touch(key);
        return values.get(key);
    }

    public void put(int key, int value) {
        if (capacity <= 0) return;
        if (values.containsKey(key)) {
            values.put(key, value);
            touch(key);
            return;
        }
        if (values.size() == capacity) {
            LinkedHashSet<Integer> lfu = buckets.get(minFreq);
            int evict = lfu.iterator().next();
            lfu.remove(evict);
            values.remove(evict);
            counts.remove(evict);
        }
        values.put(key, value);
        counts.put(key, 1);
        buckets.computeIfAbsent(1, f -> new LinkedHashSet<>()).add(key);
        minFreq = 1;
    }

    private void touch(int key) {
        int f = counts.get(key);
        counts.put(key, f + 1);
        LinkedHashSet<Integer> bucket = buckets.get(f);
        bucket.remove(key);
        if (bucket.isEmpty()) {
            buckets.remove(f);
            if (minFreq == f) minFreq++;
        }
        buckets.computeIfAbsent(f + 1, x -> new LinkedHashSet<>()).add(key);
    }

    public static void main(String[] args) {
        _25LFUCache cache = new _25LFUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        Check.eq("get 1", 1, cache.get(1));          // freq(1)=2, freq(2)=1
        cache.put(3, 3);                              // evicts 2
        Check.eq("2 evicted", -1, cache.get(2));
        Check.eq("get 3", 3, cache.get(3));           // freq(3)=2, tie with 1
        cache.put(4, 4);                              // tie → evict LRU among freq 2 → key 1
        Check.eq("1 evicted (LRU tie-break)", -1, cache.get(1));
        Check.eq("get 3 again", 3, cache.get(3));
        Check.eq("get 4", 4, cache.get(4));

        _25LFUCache zero = new _25LFUCache(0);
        zero.put(0, 0);
        Check.eq("capacity 0", -1, zero.get(0));
    }
}
