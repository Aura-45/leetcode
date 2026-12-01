
class Solution {
    public ListNode partition(ListNode head, int x) {

        // Create two dummy nodes
        ListNode smallDummy = new ListNode(0);
        ListNode largeDummy = new ListNode(0);

        // Pointers
        ListNode small = smallDummy;
        ListNode large = largeDummy;

        // Traverse original linked list
        while (head != null) {

            if (head.val < x) {

                // Add node to smaller list
                small.next = head;
                small = small.next;

            } else {

                // Add node to greater/equal list
                large.next = head;
                large = large.next;
            }

            head = head.next;
        }

        // Connect both lists
        large.next = null;
        small.next = largeDummy.next;

        return smallDummy.next;
    }
}
