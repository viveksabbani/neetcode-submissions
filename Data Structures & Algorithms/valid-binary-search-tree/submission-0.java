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
    // public boolean isValidBST(TreeNode root) {
    //     if(root==null)
    //         return true;
    //     boolean left = true;
    //     boolean right = true;
    //     if(root.left!=null){
    //         if(root.val>root.left.val)
    //             left = isValidBST(root.left);
    //         else
    //             left = false;
    //     }
    //     if(root.right!=null){
    //         if(root.val<root.right.val)
    //             right = isValidBST(root.right);
    //         else
    //             right = false;
    //     }
    //     return left&&right;
    // }
    public boolean isValidBST(TreeNode root){
        return helper(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    private boolean helper(TreeNode root,long left,long right){
        if(root==null)
            return true;
        if(!(root.val>left && root.val<right))
            return false;
        return helper(root.left,left,root.val)&&helper(root.right,root.val,right);
    }
}