class Solution {
    public int findLengthOfLCIS(int[] nums) {

        int count = 1;
        int maxCount = 1;

        for (int i = 0; i < nums.length - 1; i++) {

            if (nums[i] < nums[i + 1]) {
                count++;
            } else {
                count = 1;
            }

            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }
}