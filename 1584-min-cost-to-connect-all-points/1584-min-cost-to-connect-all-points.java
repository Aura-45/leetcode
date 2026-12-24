
import java.util.*;

class Solution {

    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        boolean[] visited = new boolean[n];

        // {cost, pointIndex}
        PriorityQueue<int[]> pq =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0])
            );

        pq.offer(new int[]{0, 0});

        int totalCost = 0;
        int count = 0;

        while (!pq.isEmpty() && count < n) {

            int[] current = pq.poll();

            int cost = current[0];
            int index = current[1];

            // Already connected
            if (visited[index]) {
                continue;
            }

            // Include point in MST
            visited[index] = true;

            totalCost += cost;
            count++;

            // Explore all unvisited points
            for (int next = 0; next < n; next++) {

                if (!visited[next]) {

                    int distance =
                        Math.abs(points[index][0] - points[next][0])
                        +
                        Math.abs(points[index][1] - points[next][1]);

                    pq.offer(new int[]{distance, next});
                }
            }
        }

        return totalCost;
    }
}
