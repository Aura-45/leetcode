
import java.util.*;

class Solution {
    public int minimumEffortPath(int[][] heights) {

        int rows = heights.length;
        int cols = heights[0].length;

        // Minimum effort to reach each cell
        int[][] dist = new int[rows][cols];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // 4 directions: up, down, left, right
        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        // Min Heap: {effort, row, col}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        dist[0][0] = 0;

        pq.offer(new int[]{0, 0, 0});

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int effort = current[0];
            int row = current[1];
            int col = current[2];

            // Ignore outdated entries
            if (effort > dist[row][col]) {
                continue;
            }

            // Destination reached
            if (row == rows - 1 && col == cols - 1) {
                return effort;
            }

            // Explore all 4 directions
            for (int[] dir : directions) {

                int newRow = row + dir[0];
                int newCol = col + dir[1];

                // Check boundaries
                if (newRow >= 0 && newRow < rows &&
                    newCol >= 0 && newCol < cols) {

                    int difference = Math.abs(
                        heights[row][col] -
                        heights[newRow][newCol]
                    );

                    // Maximum effort along this path
                    int newEffort = Math.max(
                        effort, difference
                    );

                    // Relaxation
                    if (newEffort < dist[newRow][newCol]) {

                        dist[newRow][newCol] = newEffort;

                        pq.offer(new int[]{
                            newEffort, newRow, newCol
                        });
                    }
                }
            }
        }

        return 0;
    }
}
