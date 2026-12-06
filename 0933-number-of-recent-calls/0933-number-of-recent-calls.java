
import java.util.*;

class RecentCounter {

    Queue<Integer> queue;

    public RecentCounter() {
        queue = new LinkedList<>();
    }

    public int ping(int t) {

        // Step 1: Add new request
        queue.offer(t);

        // Step 2: Remove outdated requests
        while (!queue.isEmpty() &&
               queue.peek() < t - 3000) {

            queue.poll();
        }

        // Step 3: Return number of recent requests
        return queue.size();
    }
}
