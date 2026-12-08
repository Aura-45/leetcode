
import java.util.*;

class Solution {
    public int findTheWinner(int n, int k) {

        Queue<Integer> queue = new LinkedList<>();

        // Add all friends
        for (int i = 1; i <= n; i++) {
            queue.offer(i);
        }

        while (queue.size() > 1) {

            // Move k-1 friends to the back
            for (int i = 1; i < k; i++) {
                queue.offer(queue.poll());
            }

            // Eliminate kth friend
            queue.poll();
        }

        return queue.peek();
    }
}
