
class Solution {

    int m, n;

    int[][] dp;

    int[] dx = {-1, 1, 0, 0};
    int[] dy = {0, 0, -1, 1};

    public int longestIncreasingPath(int[][] matrix) {

        m = matrix.length;
        n = matrix[0].length;

        dp = new int[m][n];

        int ans = 0;

        for(int i = 0; i < m; i++) {

            for(int j = 0; j < n; j++) {

                ans = Math.max(ans, dfs(matrix, i, j));
            }
        }

        return ans;
    }

    public int dfs(int[][] matrix, int i, int j) {

        if(dp[i][j] != 0) {
            return dp[i][j];
        }

        int max = 1;

        for(int k = 0; k < 4; k++) {

            int ni = i + dx[k];
            int nj = j + dy[k];

            if(ni >= 0 && nj >= 0 &&
               ni < m && nj < n &&
               matrix[ni][nj] > matrix[i][j]) {

                max = Math.max(max,
                    1 + dfs(matrix, ni, nj));
            }
        }

        return dp[i][j] = max;
    }
}
