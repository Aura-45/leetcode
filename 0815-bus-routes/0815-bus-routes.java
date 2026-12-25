
import java.util.*;

class Solution {

    public int numBusesToDestination(
        int[][] routes, int source, int target) {

        if (source == target) {
            return 0;
        }

        // Stop -> Bus routes
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < routes.length; i++) {

            for (int stop : routes[i]) {

                map.putIfAbsent(stop, new ArrayList<>());

                map.get(stop).add(i);
            }
        }

        // Source or target unavailable
        if (!map.containsKey(source) ||
            !map.containsKey(target)) {
            return -1;
        }

        Queue<Integer> q = new LinkedList<>();

        Set<Integer> visitedStops = new HashSet<>();
        Set<Integer> visitedBuses = new HashSet<>();

        q.offer(source);
        visitedStops.add(source);

        int buses = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            buses++;

            for (int i = 0; i < size; i++) {

                int stop = q.poll();

                // Find buses passing through this stop
                for (int bus : map.get(stop)) {

                    if (visitedBuses.contains(bus)) {
                        continue;
                    }

                    visitedBuses.add(bus);

                    // Explore all stops of this bus
                    for (int nextStop : routes[bus]) {

                        if (nextStop == target) {
                            return buses;
                        }

                        if (visitedStops.add(nextStop)) {
                            q.offer(nextStop);
                        }
                    }
                }
            }
        }

        return -1;
    }
}
