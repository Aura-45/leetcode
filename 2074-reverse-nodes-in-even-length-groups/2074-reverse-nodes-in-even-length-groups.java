
class Solution {
    public ListNode reverseEvenLengthGroups(ListNode head) {

        ListNode prevGroup = null;
        ListNode curr = head;

        int groupSize = 1;

        while (curr != null) {

            // Step 1: Find actual group length
            int actualSize = 0;
            ListNode temp = curr;

            while (actualSize < groupSize && temp != null) {
                actualSize++;
                temp = temp.next;
            }

            // Step 2: Reverse if actual length is even
            if (actualSize % 2 == 0) {

                ListNode groupTail = curr;
                ListNode prev = temp;
                ListNode node = curr;

                // Reverse current group
                for (int i = 0; i < actualSize; i++) {

                    ListNode next = node.next;
                    node.next = prev;
                    prev = node;
                    node = next;
                }

                // Connect previous group
                if (prevGroup == null) {
                    head = prev;
                } else {
                    prevGroup.next = prev;
                }

                // Old head becomes tail
                prevGroup = groupTail;

                // Move to next group
                curr = temp;

            } else {

                // Odd group: No reversal
                for (int i = 0; i < actualSize; i++) {
                    prevGroup = curr;
                    curr = curr.next;
                }
            }

            groupSize++;
        }

        return head;
    }
}
