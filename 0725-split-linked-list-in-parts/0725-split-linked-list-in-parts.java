
class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {

        // Step 1: Calculate total length
        int length = 0;
        ListNode curr = head;

        while (curr != null) {
            length++;
            curr = curr.next;
        }

        // Step 2: Calculate part sizes
        int partSize = length / k;
        int extraNodes = length % k;

        // Step 3: Create k parts
        ListNode[] result = new ListNode[k];

        curr = head;

        for (int i = 0; i < k; i++) {

            result[i] = curr;

            // Earlier parts get one extra node
            int size = partSize + (i < extraNodes ? 1 : 0);

            // Move to the last node of current part
            for (int j = 0; j < size - 1; j++) {
                curr = curr.next;
            }

            // Separate current part
            if (curr != null) {
                ListNode nextPart = curr.next;
                curr.next = null;
                curr = nextPart;
            }
        }

        return result;
    }
}
