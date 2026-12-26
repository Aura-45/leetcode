
import java.util.*;

class Solution {

    public int largestPathValue(String colors, int[][] edges) {

        int n = colors.length();

        // Step 1: Adjacency List
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Step 2: Indegree
        int[] indegree = new int[n];

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            indegree[v]++;
        }

        // Step 3: Queue
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {

            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Step 4: DP
        int[][] dp = new int[n][26];

        int ans = 0;
        int count = 0;

        // Step 5: Kahn's Algorithm
        while (!queue.isEmpty()) {

            int node = queue.poll();
            count++;

            int color = colors.charAt(node) - 'a';

            dp[node][color]++;

            ans = Math.max(ans, dp[node][color]);

            for (int neighbor : adj.get(node)) {

                for (int c = 0; c < 26; c++) {

                    dp[neighbor][c] =
                        Math.max(
                            dp[neighbor][c],
                            dp[node][c]
                        );
                }

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        // Step 6: Cycle Detection
        if (count != n) {
            return -1;
        }

        return ans;
    }
}
