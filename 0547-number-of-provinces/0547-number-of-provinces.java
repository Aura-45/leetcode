
class Solution {

    public void dfs(int city, int[][] isConnected,
                    boolean[] visited) {

        // Mark current city visited
        visited[city] = true;

        // Check all cities
        for (int i = 0; i < isConnected.length; i++) {

            if (isConnected[city][i] == 1 &&
                !visited[i]) {

                dfs(i, isConnected, visited);
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {

        int n = isConnected.length;

        boolean[] visited = new boolean[n];

        int count = 0;

        // Visit every city
        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                count++;

                dfs(i, isConnected, visited);
            }
        }

        return count;
    }
}
