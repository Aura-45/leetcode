
import java.util.*;

class Solution {
    public int[] nextLargerNodes(ListNode head) {

        // Step 1: Store linked list values in an ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        ListNode curr = head;

        while (curr != null) {
            list.add(curr.val);
            curr = curr.next;
        }

        // Step 2: Create answer array
        int n = list.size();
        int[] answer = new int[n];

        // Step 3: Monotonic decreasing stack
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {

            // Find next greater element
            while (!stack.isEmpty() &&
                   list.get(i) > list.get(stack.peek())) {

                int index = stack.pop();
                answer[index] = list.get(i);
            }

            stack.push(i);
        }

        return answer;
    }
}
