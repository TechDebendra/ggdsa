package com.dsa.ds21gaps;

import java.util.Arrays;

/**
 * <h2>Floyd–Warshall — All-Pairs Shortest Paths — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Given a weighted directed graph (negative edges allowed, no negative cycles), compute the shortest
 * distance between <b>every</b> pair of vertices.
 *
 * <h3>DP formulation</h3>
 * {@code dist_k[i][j]} = shortest i → j path using only intermediate vertices from {0..k}.
 * <pre>
 * dist_k[i][j] = min( dist_{k-1}[i][j],                         // don't use k
 *                     dist_{k-1}[i][k] + dist_{k-1}[k][j] )     // go through k
 * </pre>
 * The k-dimension can be dropped (update in place) because row k and column k don't change in
 * iteration k. <b>k must be the outermost loop</b> — the most common bug.
 *
 * <h3>Negative cycle detection</h3>
 * After the algorithm, if {@code dist[i][i] &lt; 0} for any i, a negative cycle exists.
 *
 * <h3>Complexity</h3>
 * Time O(V³), space O(V²). Good for V ≤ ~400.
 *
 * <h3>Choosing a shortest-path algorithm</h3>
 * <table border="1">
 *   <caption>Shortest-path algorithm comparison</caption>
 *   <tr><th>Algorithm</th><th>Scope</th><th>Negative edges</th><th>Time</th></tr>
 *   <tr><td>BFS</td><td>single source, unweighted</td><td>n/a</td><td>O(V+E)</td></tr>
 *   <tr><td>Dijkstra</td><td>single source</td><td>No</td><td>O((V+E) log V)</td></tr>
 *   <tr><td>Bellman–Ford</td><td>single source</td><td>Yes (detects cycles)</td><td>O(V·E)</td></tr>
 *   <tr><td>Floyd–Warshall</td><td>all pairs</td><td>Yes (detects cycles)</td><td>O(V³)</td></tr>
 * </table>
 *
 * <h3>Applications</h3>
 * Find the City With the Smallest Number of Neighbors (LC 1334), transitive closure, routing tables.
 */
public class _47FloydWarshall {

    public static final int INF = Integer.MAX_VALUE / 2;

    /** @param edges {from, to, weight}; returns dist matrix with INF for unreachable pairs. */
    public static int[][] allPairsShortestPaths(int n, int[][] edges) {
        int[][] dist = new int[n][n];
        for (int[] row : dist) Arrays.fill(row, INF);
        for (int i = 0; i < n; i++) dist[i][i] = 0;
        for (int[] e : edges) dist[e[0]][e[1]] = Math.min(dist[e[0]][e[1]], e[2]);

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (dist[i][k] == INF) continue;
                for (int j = 0; j < n; j++) {
                    if (dist[k][j] != INF && dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }
        return dist;
    }

    public static boolean hasNegativeCycle(int[][] dist) {
        for (int i = 0; i < dist.length; i++) if (dist[i][i] < 0) return true;
        return false;
    }

    /** LC 1334 — undirected; city with the fewest reachable cities within threshold (largest index on tie). */
    public static int findTheCity(int n, int[][] edges, int threshold) {
        int[][] directed = new int[edges.length * 2][];
        for (int i = 0; i < edges.length; i++) {
            directed[2 * i] = edges[i];
            directed[2 * i + 1] = new int[]{edges[i][1], edges[i][0], edges[i][2]};
        }
        int[][] dist = allPairsShortestPaths(n, directed);
        int best = -1, bestCount = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) if (i != j && dist[i][j] <= threshold) count++;
            if (count <= bestCount) {
                bestCount = count;
                best = i;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1, 3}, {0, 3, 7}, {1, 0, 8}, {1, 2, 2}, {2, 0, 5}, {2, 3, 1}, {3, 0, 2}};
        int[][] d = allPairsShortestPaths(4, edges);
        Check.eq("matrix", new int[][]{{0, 3, 5, 6}, {5, 0, 2, 3}, {3, 6, 0, 1}, {2, 5, 7, 0}}, d);
        Check.eq("no negative cycle", false, hasNegativeCycle(d));
        Check.eq("negative cycle", true,
                hasNegativeCycle(allPairsShortestPaths(2, new int[][]{{0, 1, 1}, {1, 0, -2}})));
        Check.eq("LC 1334", 3, findTheCity(4, new int[][]{{0, 1, 3}, {1, 2, 1}, {1, 3, 4}, {2, 3, 1}}, 4));
    }
}
