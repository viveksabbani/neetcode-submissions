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
    private List<Integer> res;
    public List<Integer> rightSideView(TreeNode root) {
        res = new LinkedList();
        helper(root,0);
        return res;
    }
    private void helper(TreeNode node, int depth){
        if(node==null)
            return;
        if(res.size()==depth)
            res.add(node.val);
        helper(node.right,depth+1);
        helper(node.left,depth+1);
    }
}
