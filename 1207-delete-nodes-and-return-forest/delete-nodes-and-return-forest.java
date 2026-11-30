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
    List<TreeNode> result=new ArrayList<>();
        Set<Integer> deleteSet=new HashSet<>();
    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        for(int val:to_delete){
            deleteSet.add(val);
        }
        dfs(root,null);
        return result;
    }
    private void dfs(TreeNode node,TreeNode parent){
        if(node==null){
            return;
        }
        if(deleteSet.contains(node.val)){
            if(parent!=null){
            if(parent.left==node){
                parent.left=null;
            }
            else{
                parent.right=null;
            }
            
        }
        dfs(node.left,null);
            dfs(node.right,null);
        }
        else{
            if(parent==null){
                result.add(node);
            }
            dfs(node.left,node);
            dfs(node.right,node);
        }
    }
}