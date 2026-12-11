
class Solution {
    public int minimumTimeToInitialState(String word, int k) {

        int n = word.length();

        int[] z = new int[n];

        int left = 0;
        int right = 0;

        // Build Z-array
        for (int i = 1; i < n; i++) {

            if (i <= right) {
                z[i] = Math.min(right - i + 1,
                                z[i - left]);
            }

            while (i + z[i] < n &&
                   word.charAt(z[i]) == word.charAt(i + z[i])) {
                z[i]++;
            }

            if (i + z[i] - 1 > right) {
                left = i;
                right = i + z[i] - 1;
            }
        }

        // Check every k characters
        for (int i = k; i < n; i += k) {

            if (z[i] >= n - i) {
                return i / k;
            }
        }

        return (n + k - 1) / k;
    }
}
