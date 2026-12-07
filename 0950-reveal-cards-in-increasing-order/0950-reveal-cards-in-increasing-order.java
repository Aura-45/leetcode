
import java.util.*;

class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {

        int n = deck.length;

        // Sort the cards
        Arrays.sort(deck);

        // Create a queue of indices
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            queue.offer(i);
        }

        int[] ans = new int[n];

        // Arrange cards in reveal order
        for (int card : deck) {

            // Place smallest available card
            int index = queue.poll();
            ans[index] = card;

            // Move next index to the back
            if (!queue.isEmpty()) {
                queue.offer(queue.poll());
            }
        }

        return ans;
    }
}
