/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<Integer> ans=new ArrayList<>();
    List<List<Integer>> result=new ArrayList<>();
    Queue<TreeNode> queue=new LinkedList<>();
    int depth=0;
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if(root==null) return result;
        queue.offer(root);
        while(!queue.isEmpty()){
            
            int size=queue.size();
           for(int i=0;i<size;i++){
            TreeNode node=queue.poll();

            ans.add(node.val);
                    if(node.left!=null){
                        queue.offer(node.left);
                    }
                    if(node.right!=null){
                        queue.offer(node.right);
                    }

                 

           }
           if(depth%2==1){
            Collections.reverse(ans);
           }
           result.add(new ArrayList<>(ans));
           ans.clear();
            depth++;

        }
        return result;

        
    }
}