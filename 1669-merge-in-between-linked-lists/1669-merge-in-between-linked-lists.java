
class Solution {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {

        // Step 1: Find the node just before index a
        ListNode prev = list1;

        for (int i = 0; i < a - 1; i++) {
            prev = prev.next;
        }

        // Step 2: Find the node at index b
        ListNode after = prev;

        for (int i = 0; i < b - a + 2; i++) {
            after = after.next;
        }

        // Step 3: Connect list1's previous node to list2
        prev.next = list2;

        // Step 4: Find the last node of list2
        ListNode tail = list2;

        while (tail.next != null) {
            tail = tail.next;
        }

        // Step 5: Connect list2 to remaining list1
        tail.next = after;

        return list1;
    }
}
