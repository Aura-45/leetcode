
import java.util.*;

class Solution {
    public ListNode removeZeroSumSublists(ListNode head) {

        // Dummy node
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Step 1: Store prefix sums and their last occurrence
        Map<Integer, ListNode> map = new HashMap<>();

        int prefixSum = 0;
        ListNode curr = dummy;

        while (curr != null) {
            prefixSum += curr.val;
            map.put(prefixSum, curr);
            curr = curr.next;
        }

        // Step 2: Remove zero-sum sequences
        prefixSum = 0;
        curr = dummy;

        while (curr != null) {
            prefixSum += curr.val;

            // Jump to the last node with same prefix sum
            curr.next = map.get(prefixSum).next;

            curr = curr.next;
        }

        return dummy.next;
    }
}
