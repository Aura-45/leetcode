
import java.util.*;

class Solution {

    int[] parent;
    int[] rank;

    public List<List<String>> accountsMerge(
        List<List<String>> accounts) {

        int n = accounts.size();

        parent = new int[n];
        rank = new int[n];

        // Step 1: Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Map email to account index
        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            List<String> account = accounts.get(i);

            for (int j = 1; j < account.size(); j++) {

                String email = account.get(j);

                if (map.containsKey(email)) {

                    union(i, map.get(email));

                } else {

                    map.put(email, i);
                }
            }
        }

        // Step 3: Group emails by parent
        HashMap<Integer, TreeSet<String>> groups =
            new HashMap<>();

        for (String email : map.keySet()) {

            int root = find(map.get(email));

            groups.computeIfAbsent(
                root, x -> new TreeSet<>()
            ).add(email);
        }

        // Step 4: Build final answer
        List<List<String>> result = new ArrayList<>();

        for (int root : groups.keySet()) {

            List<String> merged = new ArrayList<>();

            merged.add(accounts.get(root).get(0));

            merged.addAll(groups.get(root));

            result.add(merged);
        }

        return result;
    }

    // Find with path compression
    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Union by rank
    public void union(int u, int v) {

        int pu = find(u);
        int pv = find(v);

        if (pu == pv) {
            return;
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
    }
}
