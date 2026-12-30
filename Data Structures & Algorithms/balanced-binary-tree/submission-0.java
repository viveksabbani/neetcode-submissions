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
    public boolean isBalanced(TreeNode root) {
        // return recurse(root)[0]==1;
        return recurse(root)!=-1;
    }
    // private int[] recurse(TreeNode root){
    //     if(root==null){
    //         return new int[]{1,0};
    //     }
    //     int left[] = recurse(root.left);
    //     int right[] = recurse(root.right);
    //     boolean bal = left[0]==1&&right[0]==1&&(Math.abs(left[1]-right[1])<=1);
    //     return new int[]{bal?1:0,1+Math.max(left[1],right[1])};
    // }
    //Using single int insted of int[]
    private int recurse(TreeNode root){
        if(root==null)
            return 0;
        int left = recurse(root.left);
        int right = recurse(root.right);
        if(left==-1 || right==-1)
            return -1;
        if(Math.abs(left-right)>1)
            return -1;
        return 1+Math.max(left,right);
        
    }
}
