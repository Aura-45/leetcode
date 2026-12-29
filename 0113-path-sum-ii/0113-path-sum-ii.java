import java.util.*;

class Solution {

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        List<List<Integer>> result = new ArrayList<>();

        List<Integer> path = new ArrayList<>();

        dfs(root, targetSum, path, result);

        return result;
    }

    public void dfs(TreeNode root, int targetSum,
                    List<Integer> path,
                    List<List<Integer>> result) {

        if (root == null) {
            return;
        }

        // Add current node
        path.add(root.val);

        // Check leaf node and target sum
        if (root.left == null && root.right == null
                && targetSum == root.val) {

            result.add(new ArrayList<>(path));
        }

        // Explore left and right
        dfs(root.left, targetSum - root.val, path, result);

        dfs(root.right, targetSum - root.val, path, result);

        // Backtracking
        path.remove(path.size() - 1);
    }
}