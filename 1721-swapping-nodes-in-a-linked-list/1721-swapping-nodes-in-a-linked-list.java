
class Solution {
    public ListNode swapNodes(ListNode head, int k) {

        // Step 1: Find kth node from beginning
        ListNode first = head;

        for (int i = 1; i < k; i++) {
            first = first.next;
        }

        // Step 2: Find kth node from end
        ListNode fast = first;
        ListNode second = head;

        while (fast.next != null) {
            fast = fast.next;
            second = second.next;
        }

        // Step 3: Swap values
        int temp = first.val;
        first.val = second.val;
        second.val = temp;

        return head;
    }
}
