
import java.util.*;

class Solution {

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        int n = rooms.size();

        // Step 1: Queue
        Queue<Integer> queue = new ArrayDeque<>();

        // Step 2: Visited array
        boolean[] visited = new boolean[n];

        // Step 3: Start from room 0
        queue.offer(0);
        visited[0] = true;

        int count = 1;

        // Step 4: BFS
        while (!queue.isEmpty()) {

            int room = queue.poll();

            // Step 5: Collect all keys
            for (int key : rooms.get(room)) {

                if (!visited[key]) {

                    visited[key] = true;

                    count++;

                    queue.offer(key);
                }
            }
        }

        // Step 6: Check all rooms visited
        return count == n;
    }
}
