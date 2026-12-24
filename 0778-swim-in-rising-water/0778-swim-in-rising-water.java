
import java.util.*;

class Solution {
    public int swimInWater(int[][] grid) {

        int n = grid.length;

        boolean[][] visited = new boolean[n][n];

        // Min Heap: {elevation, row, col}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        // Starting cell
        pq.offer(new int[]{grid[0][0], 0, 0});

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int time = current[0];
            int row = current[1];
            int col = current[2];

            // Already visited
            if (visited[row][col]) {
                continue;
            }

            visited[row][col] = true;

            // Destination reached
            if (row == n - 1 && col == n - 1) {
                return time;
            }

            // Explore 4 directions
            for (int[] dir : directions) {

                int newRow = row + dir[0];
                int newCol = col + dir[1];

                if (newRow >= 0 && newRow < n &&
                    newCol >= 0 && newCol < n &&
                    !visited[newRow][newCol]) {

                    int newTime = Math.max(
                        time,
                        grid[newRow][newCol]
                    );

                    pq.offer(new int[]{
                        newTime, newRow, newCol
                    });
                }
            }
        }

        return -1;
    }
}
