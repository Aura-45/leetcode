
class Solution {
    public int numberOfArithmeticSlices(int[] nums) {

        int n = nums.length;

        Map<Long, Integer>[] dp = new HashMap[n];

        for (int i = 0; i < n; i++) {
            dp[i] = new HashMap<>();
        }

        int count = 0;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {

                long diff = (long) nums[i] - nums[j];

                int previous = dp[j].getOrDefault(diff, 0);

                count += previous;

                dp[i].put(
                    diff,
                    dp[i].getOrDefault(diff, 0) + previous + 1
                );
            }
        }

        return count;
    }
}
