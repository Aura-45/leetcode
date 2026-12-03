
import java.util.HashMap;

class LFUCache {

    class Node {
        int key;
        int value;
        int freq;

        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    class DoublyLinkedList {
        Node head;
        Node tail;
        int size;

        DoublyLinkedList() {
            head = new Node(0, 0);
            tail = new Node(0, 0);

            head.next = tail;
            tail.prev = head;
            size = 0;
        }

        // Insert at front (Most Recently Used)
        void addFirst(Node node) {
            node.next = head.next;
            node.prev = head;

            head.next.prev = node;
            head.next = node;

            size++;
        }

        // Remove a node
        void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;

            size--;
        }

        // Remove Least Recently Used node
        Node removeLast() {
            if (size == 0) {
                return null;
            }

            Node node = tail.prev;
            remove(node);

            return node;
        }

        boolean isEmpty() {
            return size == 0;
        }
    }

    private HashMap<Integer, Node> keyMap;
    private HashMap<Integer, DoublyLinkedList> freqMap;

    private int capacity;
    private int minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;

        keyMap = new HashMap<>();
        freqMap = new HashMap<>();

        minFreq = 0;
    }

    // Increase frequency of a node
    private void updateFreq(Node node) {

        int oldFreq = node.freq;

        DoublyLinkedList oldList = freqMap.get(oldFreq);

        oldList.remove(node);

        // Update minimum frequency
        if (oldFreq == minFreq && oldList.isEmpty()) {
            minFreq++;
        }

        node.freq++;

        DoublyLinkedList newList = freqMap.get(node.freq);

        if (newList == null) {
            newList = new DoublyLinkedList();
            freqMap.put(node.freq, newList);
        }

        newList.addFirst(node);
    }

    public int get(int key) {

        if (!keyMap.containsKey(key)) {
            return -1;
        }

        Node node = keyMap.get(key);

        updateFreq(node);

        return node.value;
    }

    public void put(int key, int value) {

        if (capacity == 0) {
            return;
        }

        // If key already exists
        if (keyMap.containsKey(key)) {

            Node node = keyMap.get(key);

            node.value = value;

            updateFreq(node);

            return;
        }

        // Evict LFU key when cache is full
        if (keyMap.size() == capacity) {

            DoublyLinkedList list = freqMap.get(minFreq);

            Node lru = list.removeLast();

            keyMap.remove(lru.key);
        }

        // Insert new node
        Node newNode = new Node(key, value);

        keyMap.put(key, newNode);

        DoublyLinkedList list = freqMap.get(1);

        if (list == null) {
            list = new DoublyLinkedList();
            freqMap.put(1, list);
        }

        list.addFirst(newNode);

        minFreq = 1;
    }
}
