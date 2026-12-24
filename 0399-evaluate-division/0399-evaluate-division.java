
class Solution {

    public double[] calcEquation(
        List<List<String>> equations,
        double[] values,
        List<List<String>> queries) {

        Map<String, Map<String, Double>> graph = new HashMap<>();

        // Step 1: Build Graph
        for (int i = 0; i < equations.size(); i++) {

            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);

            double value = values[i];

            graph.putIfAbsent(a, new HashMap<>());
            graph.putIfAbsent(b, new HashMap<>());

            graph.get(a).put(b, value);
            graph.get(b).put(a, 1.0 / value);
        }

        // Step 2: Process Queries
        double[] result = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {

            String start = queries.get(i).get(0);
            String end = queries.get(i).get(1);

            Set<String> visited = new HashSet<>();

            result[i] = dfs(start, end, graph, visited);
        }

        return result;
    }

    // Step 3: DFS
    private double dfs(
        String current,
        String target,
        Map<String, Map<String, Double>> graph,
        Set<String> visited) {

        // Undefined variable
        if (!graph.containsKey(current) ||
            !graph.containsKey(target)) {
            return -1.0;
        }

        // Same variable
        if (current.equals(target)) {
            return 1.0;
        }

        visited.add(current);

        // Explore neighbours
        for (Map.Entry<String, Double> entry :
             graph.get(current).entrySet()) {

            String neighbour = entry.getKey();
            double weight = entry.getValue();

            if (!visited.contains(neighbour)) {

                double answer = dfs(
                    neighbour, target, graph, visited
                );

                if (answer != -1.0) {
                    return weight * answer;
                }
            }
        }

        return -1.0;
    }
}
