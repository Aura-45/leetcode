class Solution {

    public TreeNode searchBST(TreeNode root, int val) {

        // Base condition
        if (root == null || root.val == val) {
            return root;
        }

        // Search in left subtree
        if (val < root.val) {
            return searchBST(root.left, val);
        }

        // Search in right subtree
        return searchBST(root.right, val);
    }
}