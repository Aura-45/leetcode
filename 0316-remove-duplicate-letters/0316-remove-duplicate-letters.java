class Solution {
    public String removeDuplicateLetters(String s) {

        int[] frequency = new int[26];
        boolean[] visited = new boolean[26];

        StringBuilder stack = new StringBuilder();

        // Step 1: Calculate frequency
        for (char ch : s.toCharArray()) {
            frequency[ch - 'a']++;
        }

        // Step 2: Traverse string
        for (char ch : s.toCharArray()) {

            int index = ch - 'a';

            // Current character is now processed
            frequency[index]--;

            // Skip if already present
            if (visited[index]) {
                continue;
            }

            // Remove larger characters if they appear again later
            while (stack.length() > 0 &&
                   stack.charAt(stack.length() - 1) > ch &&
                   frequency[stack.charAt(stack.length() - 1) - 'a'] > 0) {

                char removed = stack.charAt(stack.length() - 1);

                stack.deleteCharAt(stack.length() - 1);

                visited[removed - 'a'] = false;
            }

            // Add current character
            stack.append(ch);
            visited[index] = true;
        }

        return stack.toString();
    }
}