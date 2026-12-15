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
    Queue<TreeNode> queue=new LinkedList<>();
    int max=Integer.MIN_VALUE;
    int sum=0;
    int ans=1;
    int depth=1;
    public int maxLevelSum(TreeNode root) {
        queue.offer(root);
        while(!queue.isEmpty()){
            int size=queue.size();
            for(int i=0;i<size;i++){
                TreeNode node=queue.poll();
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }
                sum+=node.val;
            }
           if(sum>max){
            ans=depth;
            max=sum;
           }
            
            sum=0;
            depth++;
        }
        return ans;
        
    }
}