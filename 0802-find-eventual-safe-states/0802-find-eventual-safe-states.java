
class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n = graph.length;

        List<List<Integer>> reverse = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            reverse.add(new ArrayList<>());
        }

        int[] outdegree = new int[n];

        // Reverse graph + outdegree
        for(int i = 0; i < n; i++) {

            outdegree[i] = graph[i].length;

            for(int neighbour : graph[i]) {
                reverse.get(neighbour).add(i);
            }
        }

        Queue<Integer> q = new LinkedList<>();

        // Terminal nodes
        for(int i = 0; i < n; i++) {
            if(outdegree[i] == 0) {
                q.add(i);
            }
        }

        List<Integer> ans = new ArrayList<>();

        while(!q.isEmpty()) {

            int node = q.poll();

            ans.add(node);

            for(int neighbour : reverse.get(node)) {

                outdegree[neighbour]--;

                if(outdegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }

        Collections.sort(ans);

        return ans;
    }
}
