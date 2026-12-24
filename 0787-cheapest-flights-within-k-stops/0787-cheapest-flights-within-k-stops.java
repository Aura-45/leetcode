
import java.util.*;

class Solution {

    public int findCheapestPrice(
        int n,
        int[][] flights,
        int src,
        int dst,
        int k
    ) {

        // Step 1: Initialize distance array
        int[] dist = new int[n];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[src] = 0;

        // Step 2: At most k+1 flights
        for (int i = 0; i <= k; i++) {

            // Copy previous distances
            int[] temp = dist.clone();

            // Step 3: Relax all edges
            for (int[] flight : flights) {

                int u = flight[0];
                int v = flight[1];
                int price = flight[2];

                // Source must be reachable
                if (dist[u] != Integer.MAX_VALUE) {

                    int newPrice = dist[u] + price;

                    if (newPrice < temp[v]) {
                        temp[v] = newPrice;
                    }
                }
            }

            // Update distance array
            dist = temp;
        }

        // Step 4: Return answer
        return dist[dst] == Integer.MAX_VALUE
            ? -1
            : dist[dst];
    }
}
