class Solution {

    public int closedIsland(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        // Step 1: First and last row
        for (int j = 0; j < n; j++) {

            if (grid[0][j] == 0) {
                dfs(grid, 0, j);
            }

            if (grid[m - 1][j] == 0) {
                dfs(grid, m - 1, j);
            }
        }

        // Step 2: First and last column
        for (int i = 0; i < m; i++) {

            if (grid[i][0] == 0) {
                dfs(grid, i, 0);
            }

            if (grid[i][n - 1] == 0) {
                dfs(grid, i, n - 1);
            }
        }

        // Step 3: Count remaining islands
        int count = 0;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {

                    count++;

                    dfs(grid, i, j);
                }
            }
        }

        return count;
    }

    private void dfs(int[][] grid, int row, int col) {

        int m = grid.length;
        int n = grid[0].length;

        // Boundary and water check
        if (row < 0 || col < 0 ||
            row >= m || col >= n ||
            grid[row][col] == 1) {

            return;
        }

        // Mark visited
        grid[row][col] = 1;

        // Four directions
        dfs(grid, row - 1, col); // Up
        dfs(grid, row + 1, col); // Down
        dfs(grid, row, col - 1); // Left
        dfs(grid, row, col + 1); // Right
    }
}