class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        // 1. Create graph
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        // 2. Build graph
        for (int[] p : prerequisites) {

            int course = p[0];
            int pre = p[1];

            graph.get(pre).add(course);

            indegree[course]++;
        }

        // 3. Add zero indegree nodes
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < numCourses; i++) {

            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // 4. BFS
        int[] result = new int[numCourses];
        int index = 0;

        while (!q.isEmpty()) {

            int curr = q.poll();

            result[index++] = curr;

            for (int next : graph.get(curr)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.add(next);
                }
            }
        }

        // 5. Cycle detection
        if (index != numCourses) {
            return new int[0];
        }

        return result;
    }
}