import java.util.*;

class Solution {

    public int orangesRotting(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();

        int fresh = 0;
        int minutes = 0;

        // Step 1: Add all rotten oranges
        // and count fresh oranges

        for(int i = 0; i < m; i++) {

            for(int j = 0; j < n; j++) {

                if(grid[i][j] == 2) {

                    queue.offer(new int[]{i, j});

                }
                else if(grid[i][j] == 1) {

                    fresh++;
                }
            }
        }

        // Four directions
        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        // Step 2: Multi-Source BFS

        while(!queue.isEmpty() && fresh > 0) {

            int size = queue.size();

            // Process current level
            for(int i = 0; i < size; i++) {

                int[] current = queue.poll();

                int r = current[0];
                int c = current[1];

                // Check four directions
                for(int[] dir : directions) {

                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    // Boundary check and fresh orange check
                    if(nr >= 0 && nc >= 0 &&
                       nr < m && nc < n &&
                       grid[nr][nc] == 1) {

                        // Make orange rotten
                        grid[nr][nc] = 2;

                        // Decrease fresh count
                        fresh--;

                        // Add to queue
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }

            // One minute completed
            minutes++;
        }

        // Step 3: Check remaining fresh oranges

        return fresh == 0 ? minutes : -1;
    }
}