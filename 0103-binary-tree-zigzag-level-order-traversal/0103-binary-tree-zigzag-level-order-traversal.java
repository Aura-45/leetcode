import java.util.*;

class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();

        if(root == null){
            return ans;
        }

        Queue<TreeNode> q = new LinkedList<>();

        q.add(root);

        boolean leftToRight = true;

        while(!q.isEmpty()){

            int size = q.size();

            List<Integer> list = new ArrayList<>();

            for(int i = 0; i < size; i++){

                TreeNode curr = q.poll();

                list.add(curr.val);

                if(curr.left != null){
                    q.add(curr.left);
                }

                if(curr.right != null){
                    q.add(curr.right);
                }
            }

            if(!leftToRight){
                Collections.reverse(list);
            }

            ans.add(list);

            leftToRight = !leftToRight;
        }

        return ans;
    }
}