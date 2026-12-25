
import java.util.*;

class Solution {

    List<String> result = new LinkedList<>();

    Map<String, PriorityQueue<String>> graph = new HashMap<>();

    public List<String> findItinerary(List<List<String>> tickets) {

        // Step 1: Build graph
        for (List<String> ticket : tickets) {

            String from = ticket.get(0);
            String to = ticket.get(1);

            graph.putIfAbsent(from, new PriorityQueue<>());

            graph.get(from).offer(to);
        }

        // Step 2: DFS from JFK
        dfs("JFK");

        return result;
    }

    public void dfs(String airport) {

        PriorityQueue<String> pq = graph.get(airport);

        while (pq != null && !pq.isEmpty()) {

            String next = pq.poll();

            dfs(next);
        }

        // Step 3: Add airport after visiting all edges
        result.add(0, airport);
    }
}
