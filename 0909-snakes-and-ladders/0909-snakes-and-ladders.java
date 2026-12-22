
import java.util.*;

class Solution {

    public int snakesAndLadders(int[][] board) {

        int n = board.length;
        int target = n * n;

        Queue<Integer> queue = new ArrayDeque<>();

        boolean[] visited = new boolean[target + 1];

        // Step 1: Starting square
        queue.offer(1);
        visited[1] = true;

        int moves = 0;

        // Step 2: BFS
        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                int curr = queue.poll();

                // Destination reached
                if (curr == target) {
                    return moves;
                }

                // Step 3: Dice outcomes
                for (int dice = 1; dice <= 6; dice++) {

                    int next = curr + dice;

                    if (next > target) {
                        break;
                    }

                    // Step 4: Convert square to matrix coordinates
                    int rowFromBottom = (next - 1) / n;

                    int row = n - 1 - rowFromBottom;

                    int col = (next - 1) % n;

                    if (rowFromBottom % 2 == 1) {
                        col = n - 1 - col;
                    }

                    // Step 5: Snake or ladder
                    if (board[row][col] != -1) {

                        next = board[row][col];
                    }

                    // Step 6: Visited check
                    if (!visited[next]) {

                        visited[next] = true;

                        queue.offer(next);
                    }
                }
            }

            moves++;
        }

        return -1;
    }
}
