
class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        // Dummy node
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode curr = head;

        while (curr != null) {

            // Check duplicate values
            if (curr.next != null &&
                curr.val == curr.next.val) {

                // Store duplicate value
                int duplicate = curr.val;

                // Skip all nodes having same value
                while (curr != null &&
                       curr.val == duplicate) {

                    curr = curr.next;
                }

                // Connect previous node to next unique node
                prev.next = curr;

            } else {

                // Move both pointers
                prev = curr;
                curr = curr.next;
            }
        }

        return dummy.next;
    }
}
