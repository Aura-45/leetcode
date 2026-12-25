
import java.util.*;

class Solution {

    public int minMutation(String startGene,
                           String endGene,
                           String[] bank) {

        HashSet<String> set = new HashSet<>();

        for (String gene : bank) {
            set.add(gene);
        }

        // End gene bank mein nahi hai
        if (!set.contains(endGene)) {
            return -1;
        }

        Queue<String> q = new LinkedList<>();

        q.offer(startGene);

        int count = 0;

        char[] chars = {'A', 'C', 'G', 'T'};

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                String gene = q.poll();

                if (gene.equals(endGene)) {
                    return count;
                }

                char[] arr = gene.toCharArray();

                for (int j = 0; j < arr.length; j++) {

                    char original = arr[j];

                    for (char ch : chars) {

                        arr[j] = ch;

                        String next = new String(arr);

                        if (set.contains(next)) {

                            q.offer(next);

                            set.remove(next);
                        }
                    }

                    arr[j] = original;
                }
            }

            count++;
        }

        return -1;
    }
}
