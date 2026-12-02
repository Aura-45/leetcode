
class Solution {
    public Node copyRandomList(Node head) {

        if (head == null) {
            return null;
        }

        // Step 1: Create copied nodes
        // Original: 1 -> 2 -> 3
        // After:    1 -> 1' -> 2 -> 2' -> 3 -> 3'

        Node curr = head;

        while (curr != null) {

            Node copy = new Node(curr.val);

            copy.next = curr.next;
            curr.next = copy;

            curr = copy.next;
        }

        // Step 2: Assign random pointers

        curr = head;

        while (curr != null) {

            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }

            curr = curr.next.next;
        }

        // Step 3: Separate original and copied lists

        curr = head;
        Node dummy = new Node(0);
        Node copyCurr = dummy;

        while (curr != null) {

            Node copy = curr.next;

            // Restore original list
            curr.next = copy.next;

            // Build copied list
            copyCurr.next = copy;
            copyCurr = copy;

            curr = curr.next;
        }

        return dummy.next;
    }
}
