
import java.util.*;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> stack = new Stack<>();

        for (int asteroid : asteroids) {

            boolean alive = true;

            // Collision possible only when
            // previous asteroid moves right
            // and current asteroid moves left
            while (alive && asteroid < 0 &&
                   !stack.isEmpty() && stack.peek() > 0) {

                if (stack.peek() < -asteroid) {

                    // Previous asteroid is smaller
                    stack.pop();

                } else if (stack.peek() == -asteroid) {

                    // Both asteroids are destroyed
                    stack.pop();
                    alive = false;

                } else {

                    // Current asteroid is smaller
                    alive = false;
                }
            }

            // Add asteroid if it survives
            if (alive) {
                stack.push(asteroid);
            }
        }

        // Convert stack into array
        int[] result = new int[stack.size()];

        for (int i = 0; i < stack.size(); i++) {
            result[i] = stack.get(i);
        }

        return result;
    }
}
