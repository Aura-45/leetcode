
import java.util.HashMap;

class LRUCache {

    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private HashMap<Integer, Node> map;
    private Node head;
    private Node tail;
    private int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    // Remove node from its current position
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Insert node immediately after head (Most Recently Used)
    private void insert(Node node) {
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        // Mark as recently used
        remove(node);
        insert(node);

        return node.value;
    }

    public void put(int key, int value) {

        // If key already exists, update it
        if (map.containsKey(key)) {
            Node node = map.get(key);

            remove(node);
            node.value = value;
            insert(node);

        } else {

            // Create new node
            Node node = new Node(key, value);

            map.put(key, node);
            insert(node);

            // Remove least recently used node
            if (map.size() > capacity) {
                Node lru = tail.prev;

                remove(lru);
                map.remove(lru.key);
            }
        }
    }
}
