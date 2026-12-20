package com.dsa.ds21gaps;

import java.util.Arrays;

/**
 * <h2>Kruskal's Minimum Spanning Tree — 🟠 P1</h2>
 *
 * <h3>Definitions</h3>
 * A <b>spanning tree</b> of a connected, undirected, weighted graph connects all V vertices using
 * exactly V − 1 edges and no cycles. A <b>minimum</b> spanning tree has the least total weight.
 *
 * <h3>Kruskal's algorithm (greedy, edge-centric)</h3>
 * <ol>
 *   <li>Sort all edges by weight ascending.</li>
 *   <li>For each edge (u, v, w): if u and v are in different components (Union-Find), take the edge
 *       and union them; otherwise skip it (would form a cycle).</li>
 *   <li>Stop after V − 1 edges.</li>
 * </ol>
 *
 * <h3>Why greedy works — the Cut Property</h3>
 * For any cut of the graph, the lightest edge crossing it belongs to some MST. Kruskal always picks
 * the lightest edge connecting two different components, which is the lightest edge across that cut.
 *
 * <h3>Complexity</h3>
 * O(E log E) for sorting + O(E · α(V)) for DSU → <b>O(E log E)</b>. Space O(V + E).
 *
 * <h3>Kruskal vs Prim</h3>
 * <ul>
 *   <li><b>Kruskal</b>: sorts edges; best for <b>sparse</b> graphs / edge lists.</li>
 *   <li><b>Prim</b> (already in ds19graph): grows a tree from a vertex with a min-heap;
 *       O(E log V); best for <b>dense</b> graphs / adjacency lists.</li>
 * </ul>
 *
 * <h3>Applications</h3>
 * Network cabling, clustering (stop early with k components), Min Cost to Connect All Points (LC 1584).
 */
public class _41KruskalMST {

    /**
     * @param n     vertices 0..n−1
     * @param edges each edge is {u, v, weight}
     * @return MST total weight, or −1 if the graph is disconnected
     */
    public static int mstWeight(int n, int[][] edges) {
        int[][] sorted = edges.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[2], b[2]));

        _40UnionFind uf = new _40UnionFind(n);
        int total = 0, used = 0;
        for (int[] e : sorted) {
            if (uf.union(e[0], e[1])) {
                total += e[2];
                if (++used == n - 1) break;
            }
        }
        return used == n - 1 ? total : -1;
    }

    /** LC 1584 — Min cost to connect all points with Manhattan distance (complete graph). */
    public static int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int[][] edges = new int[n * (n - 1) / 2][];
        int k = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int d = Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1]);
                edges[k++] = new int[]{i, j, d};
            }
        }
        return n == 1 ? 0 : mstWeight(n, edges);
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1, 10}, {0, 2, 6}, {0, 3, 5}, {1, 3, 15}, {2, 3, 4}};
        Check.eq("classic", 19, mstWeight(4, edges));
        Check.eq("disconnected", -1, mstWeight(4, new int[][]{{0, 1, 1}, {2, 3, 1}}));
        Check.eq("LC 1584", 20, minCostConnectPoints(new int[][]{{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}));
    }
}
