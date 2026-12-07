
import java.util.*;

class Solution {
    public int findMaxValueOfEquation(int[][] points, int k) {

        Deque<Integer> dq = new ArrayDeque<>();

        int ans = Integer.MIN_VALUE;

        for (int j = 0; j < points.length; j++) {

            int xj = points[j][0];
            int yj = points[j][1];

            // Remove points outside the valid x-distance
            while (!dq.isEmpty() &&
                   xj - points[dq.peekFirst()][0] > k) {
                dq.pollFirst();
            }

            // Calculate equation using best previous point
            if (!dq.isEmpty()) {
                int i = dq.peekFirst();

                int value = yj + xj +
                            points[i][1] - points[i][0];

                ans = Math.max(ans, value);
            }

            // Maintain decreasing order of (y - x)
            while (!dq.isEmpty() &&
                   points[dq.peekLast()][1] - points[dq.peekLast()][0]
                   <= yj - xj) {
                dq.pollLast();
            }

            dq.offerLast(j);
        }

        return ans;
    }
}
