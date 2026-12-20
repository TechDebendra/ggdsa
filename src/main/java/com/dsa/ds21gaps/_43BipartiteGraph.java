package com.dsa.ds21gaps;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * <h2>Is Graph Bipartite? (LeetCode 785) — 🔴 P0</h2>
 *
 * <h3>Definition</h3>
 * A graph is <b>bipartite</b> if its vertices can be split into two sets U and V such that every edge
 * connects a vertex in U to one in V (no edge inside a set). Equivalently: the graph is
 * <b>2-colourable</b>, or equivalently it has <b>no odd-length cycle</b>.
 *
 * <h3>Algorithm — BFS 2-colouring</h3>
 * {@code color[i]} = −1 (unvisited), 0 or 1. For each uncoloured vertex (graph may be
 * <b>disconnected</b>), BFS: colour start 0; for each neighbour, if uncoloured give it the opposite
 * colour, if it has the <b>same</b> colour → not bipartite.
 * DFS works identically; DSU also works (union all neighbours of u together; u must not share their root).
 *
 * <h3>Complexity</h3>
 * Time O(V + E), space O(V).
 *
 * <h3>Applications</h3>
 * Possible Bipartition (LC 886, "dislike" pairs), scheduling into two shifts, matching problems.
 */
public class _43BipartiteGraph {

    public static boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for (int start = 0; start < n; start++) {
            if (color[start] != -1) continue;
            color[start] = 0;
            Queue<Integer> queue = new ArrayDeque<>();
            queue.offer(start);
            while (!queue.isEmpty()) {
                int u = queue.poll();
                for (int v : graph[u]) {
                    if (color[v] == -1) {
                        color[v] = 1 - color[u];
                        queue.offer(v);
                    } else if (color[v] == color[u]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Check.eq("square (even cycle)", true, isBipartite(new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}}));
        Check.eq("triangle (odd cycle)", false, isBipartite(new int[][]{{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}));
        Check.eq("disconnected", true, isBipartite(new int[][]{{1}, {0}, {3}, {2}}));
        Check.eq("odd cycle in 2nd component", false, isBipartite(new int[][]{{}, {2, 3}, {1, 3}, {1, 2}}));
    }
}
