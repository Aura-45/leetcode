class Solution {

    public int countSubIslands(int[][] grid1, int[][] grid2) {

        int m = grid2.length;
        int n = grid2[0].length;

        int count = 0;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid2[i][j] == 1) {

                    if (dfs(grid1, grid2, i, j)) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    private boolean dfs(
        int[][] grid1,
        int[][] grid2,
        int row,
        int col
    ) {

        int m = grid2.length;
        int n = grid2[0].length;

        // Boundary or water check
        if (row < 0 || col < 0 ||
            row >= m || col >= n ||
            grid2[row][col] == 0) {

            return true;
        }

        // Mark visited
        grid2[row][col] = 0;

        // Check corresponding cell in grid1
        boolean valid = (grid1[row][col] == 1);

        // Explore all four directions
        boolean up = dfs(grid1, grid2, row - 1, col);

        boolean down = dfs(grid1, grid2, row + 1, col);

        boolean left = dfs(grid1, grid2, row, col - 1);

        boolean right = dfs(grid1, grid2, row, col + 1);

        return valid && up && down && left && right;
    }
}