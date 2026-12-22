
import java.util.*;

class Solution {

    public int[][] highestPeak(int[][] isWater) {

        int m = isWater.length;
        int n = isWater[0].length;

        int[][] height = new int[m][n];

        Queue<int[]> queue = new ArrayDeque<>();

        // Step 1: Initialize height and add water cells

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (isWater[i][j] == 1) {

                    height[i][j] = 0;

                    queue.offer(new int[]{i, j});

                } else {

                    height[i][j] = -1;
                }
            }
        }

        // Step 2: Four directions

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        // Step 3: BFS

        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int x = current[0];
            int y = current[1];

            // Step 4: Visit neighbours

            for (int d = 0; d < 4; d++) {

                int nx = x + dx[d];
                int ny = y + dy[d];

                // Step 5: Boundary + visited condition

                if (nx >= 0 && nx < m &&
                    ny >= 0 && ny < n &&
                    height[nx][ny] == -1) {

                    height[nx][ny] = height[x][y] + 1;

                    queue.offer(new int[]{nx, ny});
                }
            }
        }

        return height;
    }
}
