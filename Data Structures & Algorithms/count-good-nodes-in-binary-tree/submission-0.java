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
    public int goodNodes(TreeNode root) {
        int[] res = new int[1];
        helper(root,-101,res);
        return res[0];
    }
    private void helper(TreeNode root,int max, int[] res){
        if(root.val>=max){
            res[0]+=1;
            max = root.val;
        }
        if(root.left!=null)
            helper(root.left,max,res);
        if(root.right!=null)
            helper(root.right,max,res);
    }
}
