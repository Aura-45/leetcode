
import java.util.*;

class Solution {

    int[] parent;
    int[] rank;

    // DSU initialization
    void init(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    // Path compression
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union by rank
    boolean union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return false;
        }

        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        }
        else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        }
        else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }

        return true;
    }

    // Kruskal algorithm
    int kruskal(int n, int[][] edges, int skip, int force) {

        init(n);

        int cost = 0;
        int count = 0;

        // Force an edge
        if (force != -1) {

            int[] e = edges[force];

            union(e[0], e[1]);

            cost += e[2];
            count++;
        }

        // Process remaining edges
        for (int i = 0; i < edges.length; i++) {

            if (i == skip || i == force) {
                continue;
            }

            int[] e = edges[i];

            if (union(e[0], e[1])) {
                cost += e[2];
                count++;
            }
        }

        // MST needs exactly n-1 edges
        if (count != n - 1) {
            return -1;
        }

        return cost;
    }

    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(
        int n, int[][] edges
    ) {

        int m = edges.length;

        // Preserve original edge indices
        int[][] indexed = new int[m][4];

        for (int i = 0; i < m; i++) {
            indexed[i] = new int[]{
                edges[i][0],
                edges[i][1],
                edges[i][2],
                i
            };
        }

        // Sort by weight
        Arrays.sort(indexed, (a, b) ->
            Integer.compare(a[2], b[2])
        );

        // Create sorted edge array
        int[][] sorted = new int[m][3];

        for (int i = 0; i < m; i++) {
            sorted[i] = new int[]{
                indexed[i][0],
                indexed[i][1],
                indexed[i][2]
            };
        }

        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();

        // Original MST cost
        int originalMST = kruskal(n, sorted, -1, -1);

        // Test every edge
        for (int i = 0; i < m; i++) {

            // Experiment 1: Remove edge
            int without = kruskal(n, sorted, i, -1);

            if (without == -1 || without > originalMST) {

                critical.add(indexed[i][3]);

            } else {

                // Experiment 2: Force edge
                int with = kruskal(n, sorted, -1, i);

                if (with == originalMST) {
                    pseudo.add(indexed[i][3]);
                }
            }
        }

        List<List<Integer>> ans = new ArrayList<>();

        ans.add(critical);
        ans.add(pseudo);

        return ans;
    }
}
