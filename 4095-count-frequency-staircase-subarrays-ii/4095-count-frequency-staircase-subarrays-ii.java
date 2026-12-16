class Solution {
    public int countStaircase(int[] nums) {
        int n = nums.length;
        int ans = 0;

        // Maximum possible distinct values
        int K = 0;
        while ((long) (K + 1) * (K + 2) / 2 <= n) {
            K++;
        }

        int[] rank = new int[100001];
        int[] freq = new int[100001];

        // Store only values touched in current iteration
        int[] touched = new int[K + 1];

        for (int i = 0; i < n; i++) {

            int distinct = 0;
            int matched = 0;

            for (int j = i; j < n; j++) {

                int x = nums[j];

                // First occurrence of this value
                if (rank[x] == 0) {
                    rank[x] = ++distinct;
                    touched[distinct - 1] = x;
                }

                int r = rank[x];

                // Update matched count
                if (freq[x] == r) {
                    matched--;
                }

                freq[x]++;

                if (freq[x] == r) {
                    matched++;
                }

                // Invalid subarray
                if (freq[x] > r || distinct > K) {
                    break;
                }

                // Every distinct value has correct frequency
                if (matched == distinct) {
                    ans++;
                }
            }

            // Reset only touched values, not entire suffix
            for (int t = 0; t < distinct; t++) {
                int x = touched[t];
                rank[x] = 0;
                freq[x] = 0;
            }
        }

        return ans;
    }
}