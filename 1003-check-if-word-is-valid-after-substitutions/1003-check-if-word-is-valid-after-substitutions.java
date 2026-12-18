import java.util.*;

class Solution {
    public boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {

            stack.push(ch);

            if (ch == 'c') {

                if (stack.size() < 3) {
                    return false;
                }

                char c = stack.pop();
                char b = stack.pop();
                char a = stack.pop();

                if (a != 'a' || b != 'b' || c != 'c') {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}