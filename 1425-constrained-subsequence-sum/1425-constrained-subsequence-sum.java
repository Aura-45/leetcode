
import java.util.*;

class Solution {
    public int constrainedSubsetSum(int[] nums, int k) {

        int n = nums.length;

        int[] dp = new int[n];

        Deque<Integer> dq = new ArrayDeque<>();

        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            // Remove indices outside the valid window
            while (!dq.isEmpty() && dq.peekFirst() < i - k) {
                dq.pollFirst();
            }

            // Calculate DP
            dp[i] = nums[i];

            if (!dq.isEmpty()) {
                dp[i] = Math.max(dp[i], nums[i] + dp[dq.peekFirst()]);
            }

            // Update answer
            ans = Math.max(ans, dp[i]);

            // Maintain decreasing DP values
            while (!dq.isEmpty() && dp[dq.peekLast()] <= dp[i]) {
                dq.pollLast();
            }

            // Add current index only if its DP is positive
            if (dp[i] > 0) {
                dq.offerLast(i);
            }
        }

        return ans;
    }
}
