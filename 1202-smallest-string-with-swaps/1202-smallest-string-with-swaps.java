
import java.util.*;

class Solution {

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        // Step 1: Create DSU
        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Connect all given pairs
        for (List<Integer> pair : pairs) {

            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b, parent, rank);
        }

        // Step 3: Group characters by component
        HashMap<Integer, PriorityQueue<Character>> map =
            new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(i, parent);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Step 4: Build smallest string
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(i, parent);

            char smallest = map.get(root).poll();

            ans.append(smallest);
        }

        return ans.toString();
    }

    // Find with Path Compression
    private int find(int x, int[] parent) {

        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }

        return parent[x];
    }

    // Union by Rank
    private void union(
        int a, int b, int[] parent, int[] rank) {

        int rootA = find(a, parent);
        int rootB = find(b, parent);

        if (rootA == rootB) {
            return;
        }

        if (rank[rootA] < rank[rootB]) {

            parent[rootA] = rootB;

        } else if (rank[rootA] > rank[rootB]) {

            parent[rootB] = rootA;

        } else {

            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }
}
