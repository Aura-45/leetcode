
import java.util.*;

class Solution {
    public boolean find132pattern(int[] nums) {

        Stack<Integer> stack = new Stack<>();

        int third = Integer.MIN_VALUE;

        for (int i = nums.length - 1; i >= 0; i--) {

            // Check whether current number can be 1
            if (nums[i] < third) {
                return true;
            }

            // Find a valid 2 candidate
            while (!stack.isEmpty() &&
                   nums[i] > stack.peek()) {

                third = stack.pop();
            }

            // Store current number as a candidate
            stack.push(nums[i]);
        }

        return false;
    }
}
