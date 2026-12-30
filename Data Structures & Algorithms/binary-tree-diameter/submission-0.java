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
    public int diameterOfBinaryTree(TreeNode root) {
        int[] res = new int[1];
        recurse(root,res);
        return res[0];
    }
    private int recurse(TreeNode root,int[] res){
        if(root==null){
            return 0;
        }
        int left = recurse(root.left,res);
        int right = recurse(root.right,res);
        res[0] = Math.max(res[0],left+right);
        return 1+Math.max(left,right);
    }
}
