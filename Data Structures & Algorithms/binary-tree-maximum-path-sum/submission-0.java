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
    int maxSum=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        int val = helper(root);
        return Math.max(val,maxSum);
    }
    private int helper(TreeNode root){
        if(root==null)
            return 0;
        int left = helper(root.left);
        int right = helper(root.right);
        maxSum = Math.max(maxSum,root.val+left+right);
        int nInc = Math.max(root.val,root.val+Math.max(left,right));
        maxSum = Math.max(maxSum,nInc); 
        return nInc;
    }
}
