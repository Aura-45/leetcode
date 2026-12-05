
class Solution {
    public ListNode deleteMiddle(ListNode head) {

        // Edge case: Empty or single node
        if (head == null || head.next == null) {
            return null;
        }

        // Initialize pointers
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        // Find middle node
        while (fast != null && fast.next != null) {

            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // Delete middle node
        prev.next = slow.next;

        return head;
    }
}
