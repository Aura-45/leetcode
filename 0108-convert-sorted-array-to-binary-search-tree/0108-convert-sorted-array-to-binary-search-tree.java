class Solution {

    public TreeNode sortedArrayToBST(int[] nums) {

        return constructBST(nums, 0, nums.length - 1);
    }

    public TreeNode constructBST(int[] nums, int left, int right) {

        // Base condition
        if (left > right) {
            return null;
        }

        // Find middle element
        int mid = left + (right - left) / 2;

        // Create root node
        TreeNode root = new TreeNode(nums[mid]);

        // Build left subtree
        root.left = constructBST(nums, left, mid - 1);

        // Build right subtree
        root.right = constructBST(nums, mid + 1, right);

        return root;
    }
}