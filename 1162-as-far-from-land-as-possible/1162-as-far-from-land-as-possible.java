
import java.util.*;

class Solution {
    public int maxDistance(int[][] grid) {

        int n = grid.length;

        Queue<Integer> queue = new ArrayDeque<>();

        // Add all land cells
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {
                    queue.offer(i * n + j);
                }
            }
        }

        // No land or no water
        if (queue.isEmpty() || queue.size() == n * n) {
            return -1;
        }

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        int distance = -1;

        while (!queue.isEmpty()) {

            int size = queue.size();
            distance++;

            for (int i = 0; i < size; i++) {

                int current = queue.poll();

                int x = current / n;
                int y = current % n;

                for (int[] dir : directions) {

                    int nx = x + dir[0];
                    int ny = y + dir[1];

                    if (nx >= 0 && nx < n &&
                        ny >= 0 && ny < n &&
                        grid[nx][ny] == 0) {

                        grid[nx][ny] = 1;

                        queue.offer(nx * n + ny);
                    }
                }
            }
        }

        return distance;
    }
}
