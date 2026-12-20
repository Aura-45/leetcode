class Solution {

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int originalColor = image[sr][sc];

        // Edge case
        if (originalColor == color) {
            return image;
        }

        dfs(image, sr, sc, originalColor, color);

        return image;
    }

    public void dfs(int[][] image, int row, int col,
                    int originalColor, int color) {

        int m = image.length;
        int n = image[0].length;

        // Boundary condition
        if (row < 0 || col < 0 || row >= m || col >= n) {
            return;
        }

        // If pixel doesn't match original color
        if (image[row][col] != originalColor) {
            return;
        }

        // Change the color
        image[row][col] = color;

        // Visit all 4 directions

        // UP
        dfs(image, row - 1, col, originalColor, color);

        // DOWN
        dfs(image, row + 1, col, originalColor, color);

        // LEFT
        dfs(image, row, col - 1, originalColor, color);

        // RIGHT
        dfs(image, row, col + 1, originalColor, color);
    }
}