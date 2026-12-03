
class Solution {
    public Node flatten(Node head) {

        if (head == null) {
            return null;
        }

        Node curr = head;

        while (curr != null) {

            // Check if current node has a child
            if (curr.child != null) {

                Node nextNode = curr.next;
                Node childNode = curr.child;

                // Connect current node to child
                curr.next = childNode;
                childNode.prev = curr;

                // Child pointer must be null
                curr.child = null;

                // Find the last node of child list
                Node tail = childNode;

                while (tail.next != null) {
                    tail = tail.next;
                }

                // Connect child list to original next node
                if (nextNode != null) {
                    tail.next = nextNode;
                    nextNode.prev = tail;
                }
            }

            curr = curr.next;
        }

        return head;
    }
}
