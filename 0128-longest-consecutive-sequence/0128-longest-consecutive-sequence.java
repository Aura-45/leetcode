
import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Step 1: Add all elements into HashSet
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        // Step 2: Traverse HashSet
        for (int num : set) {

            // Step 3: Check if num is sequence starting point
            if (!set.contains(num - 1)) {

                int count = 1;
                int current = num;

                // Step 4: Find consecutive elements
                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                // Step 5: Update maximum length
                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}
