
/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;

    public Node() {
        val = 0;
        neighbors = new ArrayList<>();
    }

    public Node(int val) {
        this.val = val;
        neighbors = new ArrayList<>();
    }

    public Node(int val, List<Node> neighbors) {
        this.val = val;
        this.neighbors = neighbors;
    }
}
*/

class Solution {

    HashMap<Node, Node> map = new HashMap<>();

    public Node cloneGraph(Node node) {

        // Empty graph
        if (node == null) {
            return null;
        }

        // Already cloned
        if (map.containsKey(node)) {
            return map.get(node);
        }

        // Create new node
        Node clone = new Node(node.val);

        // Store mapping before DFS
        map.put(node, clone);

        // Clone all neighbors
        for (Node neighbor : node.neighbors) {

            clone.neighbors.add(cloneGraph(neighbor));
        }

        return clone;
    }
}
