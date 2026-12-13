import java.util.*;

class Solution {
    public int countStaircase(int[] nums) {

        int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            HashMap<Integer, Integer> freq = new HashMap<>();
            HashMap<Integer, Integer> rank = new HashMap<>();

            int invalid = 0;

            for (int j = i; j < n; j++) {

                int num = nums[j];

                if (!freq.containsKey(num)) {

                    int position = freq.size() + 1;

                    freq.put(num, 1);
                    rank.put(num, position);

                    if (position != 1) {
                        invalid++;
                    }

                } else {

                    int oldFreq = freq.get(num);
                    int expected = rank.get(num);

                    if (oldFreq != expected) {
                        invalid--;
                    }

                    int newFreq = oldFreq + 1;

                    freq.put(num, newFreq);

                    if (newFreq != expected) {
                        invalid++;
                    }

                    if (newFreq > expected) {
                        break;
                    }
                }

                if (invalid == 0) {
                    ans++;
                }
            }
        }

        return ans;
    }
}