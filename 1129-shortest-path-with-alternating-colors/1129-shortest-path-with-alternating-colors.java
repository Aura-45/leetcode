
import java.util.*;

class Solution {

    public int[] shortestAlternatingPaths(
        int n, int[][] redEdges, int[][] blueEdges) {

        List<Integer>[] red = new ArrayList[n];
        List<Integer>[] blue = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            red[i] = new ArrayList<>();
            blue[i] = new ArrayList<>();
        }

        // Build graph
        for (int[] edge : redEdges) {
            red[edge[0]].add(edge[1]);
        }

        for (int[] edge : blueEdges) {
            blue[edge[0]].add(edge[1]);
        }

        int[] ans = new int[n];

        Arrays.fill(ans, -1);

        // visited[node][color]
        boolean[][] visited = new boolean[n][2];

        Queue<int[]> q = new LinkedList<>();

        // {node, previous edge color}
        // 0 = Red, 1 = Blue
        // -1 = No previous edge
        q.offer(new int[]{0, -1});

        visited[0][0] = true;
        visited[0][1] = true;

        int distance = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                int[] curr = q.poll();

                int node = curr[0];
                int color = curr[1];

                if (ans[node] == -1) {
                    ans[node] = distance;
                }

                // Red edge allowed if previous was not Red
                if (color != 0) {

                    for (int next : red[node]) {

                        if (!visited[next][0]) {

                            visited[next][0] = true;

                            q.offer(new int[]{next, 0});
                        }
                    }
                }

                // Blue edge allowed if previous was not Blue
                if (color != 1) {

                    for (int next : blue[node]) {

                        if (!visited[next][1]) {

                            visited[next][1] = true;

                            q.offer(new int[]{next, 1});
                        }
                    }
                }
            }

            distance++;
        }

        return ans;
    }
}
