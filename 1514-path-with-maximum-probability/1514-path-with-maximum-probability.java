
import java.util.*;

class Solution {

    public double maxProbability(
        int n,
        int[][] edges,
        double[] succProb,
        int start,
        int end
    ) {

        // Step 1: Create adjacency list
        List<List<double[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Step 2: Build undirected graph
        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];

            double p = succProb[i];

            graph.get(u).add(new double[]{v, p});
            graph.get(v).add(new double[]{u, p});
        }

        // Step 3: Probability array
        double[] prob = new double[n];

        prob[start] = 1.0;

        // Step 4: Max Heap
        PriorityQueue<double[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b[1], a[1])
        );

        pq.offer(new double[]{start, 1.0});

        // Step 5: Dijkstra
        while (!pq.isEmpty()) {

            double[] current = pq.poll();

            int node = (int) current[0];

            double probability = current[1];

            // Skip outdated entries
            if (probability < prob[node]) {
                continue;
            }

            // Destination reached
            if (node == end) {
                return probability;
            }

            // Explore neighbours
            for (double[] neighbor : graph.get(node)) {

                int nextNode = (int) neighbor[0];

                double edgeProb = neighbor[1];

                double newProb = probability * edgeProb;

                if (newProb > prob[nextNode]) {

                    prob[nextNode] = newProb;

                    pq.offer(new double[]{
                        nextNode,
                        newProb
                    });
                }
            }
        }

        return 0.0;
    }
}
