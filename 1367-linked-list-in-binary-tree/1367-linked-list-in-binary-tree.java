
class Solution {

    public boolean isSubPath(ListNode head, TreeNode root) {

        if (head == null) {
            return true;
        }

        if (root == null) {
            return false;
        }

        // Try starting from the current tree node
        return checkPath(head, root)
                || isSubPath(head, root.left)
                || isSubPath(head, root.right);
    }

    private boolean checkPath(ListNode head, TreeNode root) {

        // Entire linked list matched
        if (head == null) {
            return true;
        }

        // Tree path ended but list is remaining
        if (root == null) {
            return false;
        }

        // Values do not match
        if (head.val != root.val) {
            return false;
        }

        // Continue in either downward direction
        return checkPath(head.next, root.left)
                || checkPath(head.next, root.right);
    }
}
