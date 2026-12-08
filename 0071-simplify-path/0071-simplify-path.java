
import java.util.*;

class Solution {
    public String simplifyPath(String path) {

        Stack<String> stack = new Stack<>();

        // Split path using slash
        String[] parts = path.split("/");

        for (String part : parts) {

            // Ignore empty strings and current directory
            if (part.equals("") || part.equals(".")) {
                continue;
            }

            // Move to parent directory
            else if (part.equals("..")) {

                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            // Valid directory or file name
            else {
                stack.push(part);
            }
        }

        // Construct canonical path
        StringBuilder result = new StringBuilder();

        for (String directory : stack) {
            result.append("/");
            result.append(directory);
        }

        // Root directory case
        if (result.length() == 0) {
            return "/";
        }

        return result.toString();
    }
}
