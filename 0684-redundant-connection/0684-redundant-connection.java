
class Solution {

    int[] parent;

    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;

        parent = new int[n + 1];

        // Initialize every node as its own parent
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }

        // Traverse all edges
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            // If both nodes have same parent,
            // adding this edge creates a cycle
            if (find(u) == find(v)) {
                return edge;
            }

            // Otherwise connect both nodes
            union(u, v);
        }

        return new int[0];
    }

    // Find root parent
    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Connect two components
    public void union(int u, int v) {

        int pu = find(u);
        int pv = find(v);

        if (pu != pv) {
            parent[pu] = pv;
        }
    }
}
