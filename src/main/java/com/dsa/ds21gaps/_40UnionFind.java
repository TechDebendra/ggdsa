package com.dsa.ds21gaps;

/**
 * <h2>Union-Find / Disjoint Set Union (DSU) — 🔴 P0</h2>
 * Applications: Number of Provinces (LC 547), Redundant Connection (LC 684), Kruskal's MST
 * ({@link _41KruskalMST}), Accounts Merge (LC 721), Number of Islands II (LC 305).
 *
 * <h3>What it is</h3>
 * A structure maintaining a partition of elements into disjoint sets, supporting:
 * <ul>
 *   <li>{@code find(x)} — representative (root) of x's set.</li>
 *   <li>{@code union(a, b)} — merge the sets containing a and b.</li>
 * </ul>
 * Each set is a tree stored in a {@code parent[]} array; a root points to itself.
 *
 * <h3>Two optimizations (both are expected in interviews)</h3>
 * <ol>
 *   <li><b>Path compression</b> in find: make every node on the path point directly to the root.</li>
 *   <li><b>Union by rank (or size)</b>: attach the shorter tree under the taller one.</li>
 * </ol>
 * Together: amortized <b>O(α(n))</b> per operation — inverse Ackermann, ≤ 4 for any practical n,
 * i.e. effectively constant. Either one alone gives O(log n).
 *
 * <h3>When to use DSU vs DFS/BFS</h3>
 * <ul>
 *   <li>Edges arrive <b>dynamically</b> (online connectivity) → DSU.</li>
 *   <li>Cycle detection in an <b>undirected</b> graph while adding edges → DSU
 *       (an edge whose endpoints already share a root forms a cycle).</li>
 *   <li>DSU cannot handle edge deletion or directed-graph cycles (use DFS colours / Kahn's).</li>
 * </ul>
 */
public class _40UnionFind {

    private final int[] parent;
    private final int[] rank;
    private int components;

    public _40UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        components = n;
        for (int i = 0; i < n; i++) parent[i] = i;
    }

    public int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    /** @return false if a and b were already connected (i.e. this edge would form a cycle). */
    public boolean union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return false;
        if (rank[ra] < rank[rb]) {
            parent[ra] = rb;
        } else if (rank[ra] > rank[rb]) {
            parent[rb] = ra;
        } else {
            parent[rb] = ra;
            rank[ra]++;
        }
        components--;
        return true;
    }

    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }

    public int components() {
        return components;
    }

    /** LC 547 — adjacency matrix → number of connected groups. */
    public static int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        _40UnionFind uf = new _40UnionFind(n);
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1) uf.union(i, j);
            }
        }
        return uf.components();
    }

    /** LC 684 — nodes are 1..n; return the last edge that creates a cycle. */
    public static int[] findRedundantConnection(int[][] edges) {
        _40UnionFind uf = new _40UnionFind(edges.length + 1);
        for (int[] e : edges) {
            if (!uf.union(e[0], e[1])) return e;
        }
        return new int[0];
    }

    public static void main(String[] args) {
        Check.eq("provinces 2", 2, findCircleNum(new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}));
        Check.eq("provinces 3", 3, findCircleNum(new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}));
        Check.eq("redundant", new int[]{2, 3}, findRedundantConnection(new int[][]{{1, 2}, {1, 3}, {2, 3}}));
        Check.eq("redundant 2", new int[]{1, 4},
                findRedundantConnection(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}));
        _40UnionFind uf = new _40UnionFind(5);
        uf.union(0, 1);
        uf.union(3, 4);
        Check.eq("connected", true, uf.connected(1, 0));
        Check.eq("not connected", false, uf.connected(1, 3));
    }
}
