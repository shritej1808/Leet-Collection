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
    int[] height=new int[100001];
    int[] ans=new int[100001];
    public int[] treeQueries(TreeNode root, int[] queries) {
            dfsHeight(root);
            dfs(root,0,0);
            int[] result=new int[queries.length];
            for(int i=0;i<queries.length;i++){
                result[i]=ans[queries[i]];
            }
            return result;
    }
    private int dfsHeight(TreeNode root){
        if(root==null) return -1;
        int left=dfsHeight(root.left);
        int right=dfsHeight(root.right);
        height[root.val]= 1+Math.max(left,right);
        return height[root.val];

    }
    private void dfs(TreeNode root,int depth,int maxHeight){
            if(root==null) return;

            ans[root.val]=maxHeight;
            dfs(root.left,depth+1,Math.max(maxHeight,depth+1+getHeight(root.right)));
            dfs(root.right,depth+1,Math.max(maxHeight,depth+1+getHeight(root.left)));

    }
    private int getHeight(TreeNode node){
        return (node==null)?-1:height[node.val];
    }
}