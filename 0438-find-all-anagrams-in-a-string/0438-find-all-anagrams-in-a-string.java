import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> ans = new ArrayList<>();

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        int k = p.length();

        if(s.length() < k) {
            return ans;
        }

        // Pattern frequency
        for(int i = 0; i < k; i++) {
            freq1[p.charAt(i) - 'a']++;
        }

        // First window frequency
        for(int i = 0; i < k; i++) {
            freq2[s.charAt(i) - 'a']++;
        }

        if(Arrays.equals(freq1, freq2)) {
            ans.add(0);
        }

        // Sliding Window
        for(int i = k; i < s.length(); i++) {

            // Remove old character
            freq2[s.charAt(i-k) - 'a']--;

            // Add new character
            freq2[s.charAt(i) - 'a']++;

            if(Arrays.equals(freq1, freq2)) {
                ans.add(i-k+1);
            }
        }

        return ans;
    }
}