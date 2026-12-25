
import java.util.*;

class Solution {

    Map<String, List<String>> parents = new HashMap<>();

    List<List<String>> result = new ArrayList<>();

    public List<List<String>> findLadders(
        String beginWord,
        String endWord,
        List<String> wordList) {

        Set<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord)) {
            return result;
        }

        Queue<String> q = new LinkedList<>();

        q.offer(beginWord);

        set.remove(beginWord);

        boolean found = false;

        // BFS
        while (!q.isEmpty() && !found) {

            int size = q.size();

            Set<String> visited = new HashSet<>();

            for (int i = 0; i < size; i++) {

                String word = q.poll();

                char[] arr = word.toCharArray();

                for (int j = 0; j < arr.length; j++) {

                    char original = arr[j];

                    for (char ch = 'a'; ch <= 'z'; ch++) {

                        arr[j] = ch;

                        String next = new String(arr);

                        if (set.contains(next)) {

                            if (next.equals(endWord)) {
                                found = true;
                            }

                            parents.putIfAbsent(
                                next, new ArrayList<>());

                            parents.get(next).add(word);

                            if (visited.add(next)) {
                                q.offer(next);
                            }
                        }
                    }

                    arr[j] = original;
                }
            }

            // Current level ke baad remove karo
            set.removeAll(visited);
        }

        // DFS / Backtracking
        if (found) {

            List<String> path = new ArrayList<>();

            path.add(endWord);

            dfs(endWord, beginWord, path);
        }

        return result;
    }

    private void dfs(
        String word,
        String beginWord,
        List<String> path) {

        if (word.equals(beginWord)) {

            List<String> ans = new ArrayList<>(path);

            Collections.reverse(ans);

            result.add(ans);

            return;
        }

        if (!parents.containsKey(word)) {
            return;
        }

        for (String parent : parents.get(word)) {

            path.add(parent);

            dfs(parent, beginWord, path);

            path.remove(path.size() - 1);
        }
    }
}
