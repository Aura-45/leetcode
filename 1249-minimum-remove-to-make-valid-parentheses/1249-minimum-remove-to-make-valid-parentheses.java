class Solution {
    public String minRemoveToMakeValid(String s) {

        StringBuilder result = new StringBuilder();
        int balance = 0;

        // First pass: Remove extra closing parentheses
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(') {
                balance++;
            } 
            else if (ch == ')') {
                if (balance == 0) {
                    continue;
                }
                balance--;
            }

            result.append(ch);
        }

        // Second pass: Remove extra opening parentheses
        StringBuilder answer = new StringBuilder();
        int openToRemove = balance;

        for (int i = result.length() - 1; i >= 0; i--) {

            char ch = result.charAt(i);

            if (ch == '(' && openToRemove > 0) {
                openToRemove--;
                continue;
            }

            answer.append(ch);
        }

        return answer.reverse().toString();
    }
}