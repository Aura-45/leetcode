class Solution {

    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    public int dfs(TreeNode root, int sum) {

        if (root == null) {
            return 0;
        }

        // Build the number
        sum = sum * 10 + root.val;

        // Check leaf node
        if (root.left == null && root.right == null) {
            return sum;
        }

        // Calculate left and right subtree
        return dfs(root.left, sum) +
               dfs(root.right, sum);
    }
}