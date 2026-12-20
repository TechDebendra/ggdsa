package com.dsa.ds21gaps;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/**
 * <h2>Clone Graph (LeetCode 133) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Given a node of a connected undirected graph, return a <b>deep copy</b> of the graph.
 * Each node has a value and a list of neighbours.
 *
 * <h3>Key difficulty</h3>
 * Graphs have cycles (A–B means A lists B and B lists A). Naive recursion loops forever and may create
 * duplicate copies of the same node.
 *
 * <h3>Solution — HashMap original → clone (acts as the visited set)</h3>
 * <ul>
 *   <li><b>DFS</b>: if the node is already in the map, return its clone; otherwise create the clone,
 *       <b>register it in the map before recursing</b> (breaks cycles), then clone the neighbours.</li>
 *   <li><b>BFS</b>: clone start; queue originals; for each neighbour not yet cloned, clone and enqueue;
 *       always link {@code clone(cur).neighbors.add(clone(nb))}.</li>
 * </ul>
 *
 * <h3>Complexity</h3>
 * Time O(V + E), space O(V).
 *
 * <h3>Related</h3>
 * Copy List with Random Pointer (LC 138) — identical "old → new" map idea (or interleaving for O(1) space).
 */
public class _42CloneGraph {

    static class Node {
        int val;
        List<Node> neighbors = new ArrayList<>();

        Node(int val) {
            this.val = val;
        }
    }

    public static Node cloneGraphDfs(Node node) {
        return dfs(node, new HashMap<>());
    }

    private static Node dfs(Node node, Map<Node, Node> clones) {
        if (node == null) return null;
        Node existing = clones.get(node);
        if (existing != null) return existing;
        Node copy = new Node(node.val);
        clones.put(node, copy);
        for (Node nb : node.neighbors) copy.neighbors.add(dfs(nb, clones));
        return copy;
    }

    public static Node cloneGraphBfs(Node start) {
        if (start == null) return null;
        Map<Node, Node> clones = new HashMap<>();
        clones.put(start, new Node(start.val));
        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(start);
        while (!queue.isEmpty()) {
            Node cur = queue.poll();
            for (Node nb : cur.neighbors) {
                if (!clones.containsKey(nb)) {
                    clones.put(nb, new Node(nb.val));
                    queue.offer(nb);
                }
                clones.get(cur).neighbors.add(clones.get(nb));
            }
        }
        return clones.get(start);
    }

    /** Builds a graph from a 1-indexed adjacency list (LeetCode format) and returns node 1. */
    static Node build(int[][] adj) {
        Node[] nodes = new Node[adj.length + 1];
        for (int i = 1; i <= adj.length; i++) nodes[i] = new Node(i);
        for (int i = 1; i <= adj.length; i++) {
            for (int nb : adj[i - 1]) nodes[i].neighbors.add(nodes[nb]);
        }
        return adj.length == 0 ? null : nodes[1];
    }

    /** Serializes back to adjacency list, also verifying no original node is reused. */
    static List<List<Integer>> toAdj(Node start, Node original) {
        Map<Integer, Node> seen = new HashMap<>();
        Map<Integer, Node> originals = new HashMap<>();
        collect(start, seen);
        collect(original, originals);
        List<List<Integer>> out = new ArrayList<>();
        for (int i = 1; i <= seen.size(); i++) {
            if (seen.get(i) == originals.get(i)) throw new IllegalStateException("node " + i + " not cloned");
            List<Integer> row = new ArrayList<>();
            for (Node nb : seen.get(i).neighbors) row.add(nb.val);
            out.add(row);
        }
        return out;
    }

    private static void collect(Node n, Map<Integer, Node> seen) {
        if (n == null || seen.containsKey(n.val)) return;
        seen.put(n.val, n);
        for (Node nb : n.neighbors) collect(nb, seen);
    }

    public static void main(String[] args) {
        int[][] adj = {{2, 4}, {1, 3}, {2, 4}, {1, 3}};
        List<List<Integer>> expected = List.of(List.of(2, 4), List.of(1, 3), List.of(2, 4), List.of(1, 3));
        Node g = build(adj);
        Check.eq("dfs deep copy", expected, toAdj(cloneGraphDfs(g), g));
        Check.eq("bfs deep copy", expected, toAdj(cloneGraphBfs(g), g));
        Check.eq("null", null, cloneGraphDfs(null));
    }
}
