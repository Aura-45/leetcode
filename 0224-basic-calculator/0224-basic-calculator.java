
import java.util.Stack;

class Solution {
    public int calculate(String s) {

        Stack<Integer> stack = new Stack<>();

        int result = 0;
        int number = 0;
        int sign = 1;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Case 1: Digit
            if (Character.isDigit(ch)) {

                number = number * 10 + (ch - '0');

            }

            // Case 2: Addition
            else if (ch == '+') {

                result += number * sign;

                number = 0;
                sign = 1;

            }

            // Case 3: Subtraction
            else if (ch == '-') {

                result += number * sign;

                number = 0;
                sign = -1;

            }

            // Case 4: Opening bracket
            else if (ch == '(') {

                stack.push(result);
                stack.push(sign);

                result = 0;
                sign = 1;

            }

            // Case 5: Closing bracket
            else if (ch == ')') {

                result += number * sign;

                result *= stack.pop();

                result += stack.pop();

                number = 0;

            }

            // Ignore spaces
        }

        // Add the last number
        result += number * sign;

        return result;
    }
}
