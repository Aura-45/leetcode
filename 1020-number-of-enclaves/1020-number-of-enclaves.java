class Solution {

    public int numEnclaves(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        // First and last row
        for (int j = 0; j < n; j++) {

            if (grid[0][j] == 1) {
                dfs(grid, 0, j);
            }

            if (grid[m - 1][j] == 1) {
                dfs(grid, m - 1, j);
            }
        }

        // First and last column
        for (int i = 0; i < m; i++) {

            if (grid[i][0] == 1) {
                dfs(grid, i, 0);
            }

            if (grid[i][n - 1] == 1) {
                dfs(grid, i, n - 1);
            }
        }

        // Count remaining land cells
        int count = 0;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {
                    count++;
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
            grid[row][col] == 0) {

            return;
        }

        // Mark visited
        grid[row][col] = 0;

        // Four directions
        dfs(grid, row - 1, col); // Up
        dfs(grid, row + 1, col); // Down
        dfs(grid, row, col - 1); // Left
        dfs(grid, row, col + 1); // Right
    }
}