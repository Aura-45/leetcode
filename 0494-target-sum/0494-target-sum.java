class Solution {
    public int findTargetSumWays(int[] nums, int target) {

        int n = nums.length;

        Integer[][] dp = new Integer[n][2001];

        return solve(nums, target, 0, 0, dp);
    }

    public int solve(int[] nums, int target, int i,
                     int sum, Integer[][] dp) {

        if (i == nums.length) {
            return sum == target ? 1 : 0;
        }

        if (dp[i][sum + 1000] != null) {
            return dp[i][sum + 1000];
        }

        int minus = solve(nums, target, i + 1,
                          sum - nums[i], dp);

        int plus = solve(nums, target, i + 1,
                         sum + nums[i], dp);

        return dp[i][sum + 1000] = minus + plus;
    }
}