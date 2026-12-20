class Solution {

    public int maxAreaOfIsland(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int maxArea = 0;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    int area = dfs(grid, i, j);

                    maxArea = Math.max(maxArea, area);
                }
            }
        }

        return maxArea;
    }

    private int dfs(int[][] grid, int row, int col) {

        int m = grid.length;
        int n = grid[0].length;

        // Boundary and water condition
        if (row < 0 || col < 0 ||
            row >= m || col >= n ||
            grid[row][col] == 0) {

            return 0;
        }

        // Mark visited
        grid[row][col] = 0;

        // Count current land cell
        int area = 1;

        // Up
        area += dfs(grid, row - 1, col);

        // Down
        area += dfs(grid, row + 1, col);

        // Left
        area += dfs(grid, row, col - 1);

        // Right
        area += dfs(grid, row, col + 1);

        return area;
    }
}