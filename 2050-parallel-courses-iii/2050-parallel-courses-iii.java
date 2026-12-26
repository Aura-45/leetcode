
import java.util.*;

class Solution {

    public int minimumTime(
        int n,
        int[][] relations,
        int[] time
    ) {

        // Step 1: Adjacency List
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Step 2: Indegree
        int[] indegree = new int[n];

        for(int[] r : relations) {

            int u = r[0] - 1;
            int v = r[1] - 1;

            adj.get(u).add(v);
            indegree[v]++;
        }

        // Step 3: Queue
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < n; i++) {

            if(indegree[i] == 0) {
                q.offer(i);
            }
        }

        // Step 4: DP
        int[] dp = new int[n];

        for(int i = 0; i < n; i++) {
            dp[i] = time[i];
        }

        // Step 5: Topological Sort + DP
        while(!q.isEmpty()) {

            int node = q.poll();

            for(int neighbor : adj.get(node)) {

                dp[neighbor] = Math.max(
                    dp[neighbor],
                    dp[node] + time[neighbor]
                );

                indegree[neighbor]--;

                if(indegree[neighbor] == 0) {
                    q.offer(neighbor);
                }
            }
        }

        // Step 6: Maximum completion time
        int ans = 0;

        for(int t : dp) {
            ans = Math.max(ans, t);
        }

        return ans;
    }
}
