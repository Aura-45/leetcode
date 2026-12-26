
import java.util.*;

class Solution {
    public int shortestSequence(int[] rolls, int k) {

        Set<Integer> set = new HashSet<>();

        int count = 0;

        for (int roll : rolls) {

            set.add(roll);

            if (set.size() == k) {

                count++;

                set.clear();
            }
        }

        return count + 1;
    }
}
