import java.util.*;

class Solution {

    public int pathSum(TreeNode root, int targetSum) {

        Map<Long, Integer> map = new HashMap<>();

        map.put(0L, 1);

        return dfs(root, 0L, targetSum, map);
    }

    public int dfs(TreeNode root, long sum, int target,
                   Map<Long, Integer> map) {

        if (root == null) {
            return 0;
        }

        sum += root.val;

        // Find valid paths
        int count = map.getOrDefault(sum - target, 0);

        // Store current prefix sum
        map.put(sum, map.getOrDefault(sum, 0) + 1);

        // Explore left and right
        count += dfs(root.left, sum, target, map);

        count += dfs(root.right, sum, target, map);

        // Backtracking
        map.put(sum, map.get(sum) - 1);

        return count;
    }
}