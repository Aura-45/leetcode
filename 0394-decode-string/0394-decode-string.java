
import java.util.*;

class Solution {
    public String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();

        StringBuilder current = new StringBuilder();
        int count = 0;

        for (char ch : s.toCharArray()) {

            // Case 1: Digit
            if (Character.isDigit(ch)) {
                count = count * 10 + (ch - '0');
            }

            // Case 2: Opening bracket
            else if (ch == '[') {

                countStack.push(count);
                stringStack.push(current);

                current = new StringBuilder();
                count = 0;
            }

            // Case 3: Closing bracket
            else if (ch == ']') {

                int repeat = countStack.pop();
                StringBuilder previous = stringStack.pop();

                for (int i = 0; i < repeat; i++) {
                    previous.append(current);
                }

                current = previous;
            }

            // Case 4: Normal character
            else {
                current.append(ch);
            }
        }

        return current.toString();
    }
}
