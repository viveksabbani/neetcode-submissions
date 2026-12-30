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
    public int maxPathSum(TreeNode root) {
        int[] res = new int[]{root.val};
        helper(root,res);
        return res[0];
    }
    private int helper(TreeNode root, int[] res){
        if(root==null)
            return 0;
        int left = Math.max(0,helper(root.left,res));
        int right = Math.max(0,helper(root.right,res));
        // System.out.println("result before: "+res[0]);
        res[0] = Math.max(res[0],root.val+left+right);
        // System.out.println("result after: "+res[0]);
        return root.val+Math.max(left,right);
    }
}
