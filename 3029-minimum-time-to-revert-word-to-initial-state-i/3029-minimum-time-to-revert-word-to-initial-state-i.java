
class Solution {
    public int minimumTimeToInitialState(String word, int k) {

        int n = word.length();
        
        int time = 1;

        while (time * k < n) {

            int start = time * k;

            // Check whether remaining suffix
            // matches the original prefix
            if (word.substring(start).equals(
                word.substring(0, n - start))) {

                return time;
            }

            time++;
        }

        return time;
    }
}
