
import java.util.Random;

class Skiplist {

    private static final int MAX_LEVEL = 16;

    class Node {
        int val;
        Node[] next;

        Node(int val, int level) {
            this.val = val;
            this.next = new Node[level + 1];
        }
    }

    private Node head;
    private int level;
    private Random random;

    public Skiplist() {
        head = new Node(-1, MAX_LEVEL);
        level = 0;
        random = new Random();
    }

    // Generate random level
    private int randomLevel() {
        int lvl = 0;

        while (random.nextBoolean() && lvl < MAX_LEVEL) {
            lvl++;
        }

        return lvl;
    }

    // Search operation
    public boolean search(int target) {

        Node curr = head;

        for (int i = level; i >= 0; i--) {

            while (curr.next[i] != null &&
                   curr.next[i].val < target) {

                curr = curr.next[i];
            }
        }

        curr = curr.next[0];

        return curr != null && curr.val == target;
    }

    // Add operation
    public void add(int num) {

        Node[] update = new Node[MAX_LEVEL + 1];

        Node curr = head;

        // Find insertion position at each level
        for (int i = level; i >= 0; i--) {

            while (curr.next[i] != null &&
                   curr.next[i].val < num) {

                curr = curr.next[i];
            }

            update[i] = curr;
        }

        // Generate random level
        int newLevel = randomLevel();

        if (newLevel > level) {

            for (int i = level + 1; i <= newLevel; i++) {
                update[i] = head;
            }

            level = newLevel;
        }

        // Create new node
        Node newNode = new Node(num, newLevel);

        // Insert node at all its levels
        for (int i = 0; i <= newLevel; i++) {

            newNode.next[i] = update[i].next[i];
            update[i].next[i] = newNode;
        }
    }

    // Erase operation
    public boolean erase(int num) {

        Node[] update = new Node[MAX_LEVEL + 1];

        Node curr = head;

        // Find node before target at each level
        for (int i = level; i >= 0; i--) {

            while (curr.next[i] != null &&
                   curr.next[i].val < num) {

                curr = curr.next[i];
            }

            update[i] = curr;
        }

        curr = curr.next[0];

        // Target does not exist
        if (curr == null || curr.val != num) {
            return false;
        }

        // Remove target from every level where it exists
        for (int i = 0; i <= level; i++) {

            if (update[i].next[i] == curr) {
                update[i].next[i] = curr.next[i];
            }
        }

        // Reduce empty top levels
        while (level > 0 && head.next[level] == null) {
            level--;
        }

        return true;
    }
}
