
import java.util.*;

class Solution {
    public List<Boolean> checkIfPrerequisite(
        int numCourses,
        int[][] prerequisites,
        int[][] queries
    ) {

        boolean[][] isPrerequisite =
            new boolean[numCourses][numCourses];

        // Step 1: Direct prerequisites
        for (int[] p : prerequisites) {
            isPrerequisite[p[0]][p[1]] = true;
        }

        // Step 2: Floyd-Warshall
        for (int k = 0; k < numCourses; k++) {

            for (int i = 0; i < numCourses; i++) {

                for (int j = 0; j < numCourses; j++) {

                    if (isPrerequisite[i][k] &&
                        isPrerequisite[k][j]) {

                        isPrerequisite[i][j] = true;
                    }
                }
            }
        }

        // Step 3: Answer queries
        List<Boolean> ans = new ArrayList<>();

        for (int[] q : queries) {
            ans.add(isPrerequisite[q[0]][q[1]]);
        }

        return ans;
    }
}
