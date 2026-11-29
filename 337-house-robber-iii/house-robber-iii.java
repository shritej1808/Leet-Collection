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
    int skip,take=0;
    public int rob(TreeNode root) {
        robChild(root);
        return Math.max(skip,take);
    }
    private void robChild(TreeNode root){
        if(root==null) {
            skip=0;
            take=0;
        }
        else{
        int y=root.val;
        
        robChild(root.left);
        y+=skip;
        int n=Math.max(skip,take);
        
        robChild(root.right);
        y+=skip;
        n+=Math.max(skip,take);
        
        skip=n;
        take=y;
        }

    }
}