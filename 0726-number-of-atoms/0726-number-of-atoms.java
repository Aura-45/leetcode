import java.util.*;

class Solution {
    public String countOfAtoms(String formula) {

        Stack<Map<String, Integer>> stack = new Stack<>();

        stack.push(new HashMap<>());

        int i = 0;
        int n = formula.length();

        while (i < n) {

            char ch = formula.charAt(i);

            // Case 1: Opening Parenthesis
            if (ch == '(') {

                stack.push(new HashMap<>());
                i++;
            }

            // Case 2: Closing Parenthesis
            else if (ch == ')') {

                Map<String, Integer> current = stack.pop();

                i++;

                int multiplier = 0;

                // Read multiplier after ')'
                while (i < n && Character.isDigit(formula.charAt(i))) {

                    multiplier = multiplier * 10
                               + (formula.charAt(i) - '0');

                    i++;
                }

                if (multiplier == 0) {
                    multiplier = 1;
                }

                // Merge multiplied counts into previous map
                Map<String, Integer> parent = stack.peek();

                for (String element : current.keySet()) {

                    int count = current.get(element) * multiplier;

                    parent.put(
                        element,
                        parent.getOrDefault(element, 0) + count
                    );
                }
            }

            // Case 3: Element
            else {

                StringBuilder element = new StringBuilder();

                // Read uppercase character
                element.append(formula.charAt(i));
                i++;

                // Read lowercase characters
                while (i < n &&
                       Character.isLowerCase(formula.charAt(i))) {

                    element.append(formula.charAt(i));
                    i++;
                }

                // Read element count
                int count = 0;

                while (i < n && Character.isDigit(formula.charAt(i))) {

                    count = count * 10
                          + (formula.charAt(i) - '0');

                    i++;
                }

                if (count == 0) {
                    count = 1;
                }

                String name = element.toString();

                Map<String, Integer> current = stack.peek();

                current.put(
                    name,
                    current.getOrDefault(name, 0) + count
                );
            }
        }

        // Sort elements alphabetically
        TreeMap<String, Integer> sorted = new TreeMap<>(stack.pop());

        // Build final answer
        StringBuilder result = new StringBuilder();

        for (String element : sorted.keySet()) {

            result.append(element);

            int count = sorted.get(element);

            if (count > 1) {
                result.append(count);
            }
        }

        return result.toString();
    }
}