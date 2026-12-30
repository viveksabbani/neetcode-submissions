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
    public int maxDepth(TreeNode root) {
        Queue<TreeNode> q = new LinkedList();
        int count=0;
        if(root==null)
            return 0;
        q.add(root);
        while(!q.isEmpty()){
            int size = q.size();
            count++;
            while(size-->0){
                TreeNode node = q.remove();
                if(node.right!=null)
                    q.add(node.right);
                if(node.left!=null)
                    q.add(node.left);
            }
        }
        return count;
    }
}
