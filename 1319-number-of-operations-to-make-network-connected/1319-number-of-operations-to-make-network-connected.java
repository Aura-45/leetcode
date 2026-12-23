
class Solution {

    int[] parent;
    int[] rank;

    public int makeConnected(int n, int[][] connections) {

        // Step 1: Check available cables
        if (connections.length < n - 1) {
            return -1;
        }

        parent = new int[n];
        rank = new int[n];

        // Step 2: Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        int components = n;

        // Step 3: Process all connections
        for (int[] edge : connections) {

            int u = edge[0];
            int v = edge[1];

            // If both computers belong to different components
            if (union(u, v)) {
                components--;
            }
        }

        // Step 4: Minimum operations
        return components - 1;
    }

    // Find parent with path compression
    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Union by rank
    public boolean union(int u, int v) {

        int pu = find(u);
        int pv = find(v);

        // Already connected
        if (pu == pv) {
            return false;
        }

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        }
        else if (rank[pu] > rank[pv]) {
            parent[pv] = pu;
        }
        else {
            parent[pv] = pu;
            rank[pu]++;
        }

        return true;
    }
}
