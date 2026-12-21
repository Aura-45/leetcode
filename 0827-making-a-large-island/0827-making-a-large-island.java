import java.util.*;

class Solution {

    public int largestIsland(int[][] grid) {

        int n = grid.length;

        // Store island areas
        Map<Integer, Integer> area = new HashMap<>();

        int id = 2;

        // Phase 1: Label all existing islands
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    int size = dfs(grid, i, j, id);

                    area.put(id, size);

                    id++;
                }
            }
        }

        int maxArea = 0;

        // Find largest existing island
        for (int size : area.values()) {
            maxArea = Math.max(maxArea, size);
        }

        // Phase 2: Try converting every 0 into 1
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {

                    Set<Integer> uniqueIslands = new HashSet<>();

                    int newArea = 1;

                    // Four directions

                    // Up
                    if (i > 0 && grid[i - 1][j] > 1) {
                        uniqueIslands.add(grid[i - 1][j]);
                    }

                    // Down
                    if (i < n - 1 && grid[i + 1][j] > 1) {
                        uniqueIslands.add(grid[i + 1][j]);
                    }

                    // Left
                    if (j > 0 && grid[i][j - 1] > 1) {
                        uniqueIslands.add(grid[i][j - 1]);
                    }

                    // Right
                    if (j < n - 1 && grid[i][j + 1] > 1) {
                        uniqueIslands.add(grid[i][j + 1]);
                    }

                    // Add unique island areas
                    for (int islandId : uniqueIslands) {
                        newArea += area.get(islandId);
                    }

                    maxArea = Math.max(maxArea, newArea);
                }
            }
        }

        // If grid contains only 1s, return n*n
        return maxArea;
    }

    private int dfs(int[][] grid, int r, int c, int id) {

        int n = grid.length;

        // Boundary and visited check
        if (r < 0 || c < 0 || r >= n || c >= n ||
            grid[r][c] != 1) {
            return 0;
        }

        // Mark island with unique ID
        grid[r][c] = id;

        int area = 1;

        area += dfs(grid, r - 1, c, id);
        area += dfs(grid, r + 1, c, id);
        area += dfs(grid, r, c - 1, id);
        area += dfs(grid, r, c + 1, id);

        return area;
    }
}