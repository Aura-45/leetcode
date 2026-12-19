import java.util.*;

class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {

        int[] result = new int[n];

        Stack<Integer> stack = new Stack<>();

        int prevTime = 0;

        for (String log : logs) {

            String[] parts = log.split(":");

            int id = Integer.parseInt(parts[0]);
            String type = parts[1];
            int timestamp = Integer.parseInt(parts[2]);

            // Function starts
            if (type.equals("start")) {

                // Previous function execution time
                if (!stack.isEmpty()) {
                    result[stack.peek()] += timestamp - prevTime;
                }

                stack.push(id);

                prevTime = timestamp;
            }

            // Function ends
            else {

                int functionId = stack.pop();

                result[functionId] += timestamp - prevTime + 1;

                prevTime = timestamp + 1;
            }
        }

        return result;
    }
}