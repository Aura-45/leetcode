
import java.util.*;

class Solution {

    public int nearestExit(char[][] maze, int[] entrance) {

        int m = maze.length;
        int n = maze[0].length;

        Queue<int[]> queue = new ArrayDeque<>();

        // Step 1: Add entrance
        queue.offer(new int[]{
            entrance[0],
            entrance[1],
            0
        });

        // Mark entrance visited
        maze[entrance[0]][entrance[1]] = '+';

        // Step 2: Four directions
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        // Step 3: BFS
        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int x = current[0];
            int y = current[1];
            int steps = current[2];

            // Step 4: Check four directions
            for (int d = 0; d < 4; d++) {

                int nx = x + dx[d];
                int ny = y + dy[d];

                // Step 5: Boundary check
                if (nx >= 0 && nx < m &&
                    ny >= 0 && ny < n &&
                    maze[nx][ny] == '.') {

                    // Step 6: Check exit
                    if (nx == 0 || nx == m - 1 ||
                        ny == 0 || ny == n - 1) {

                        return steps + 1;
                    }

                    // Step 7: Mark visited
                    maze[nx][ny] = '+';

                    // Step 8: Add to Queue
                    queue.offer(new int[]{
                        nx, ny, steps + 1
                    });
                }
            }
        }

        return -1;
    }
}
