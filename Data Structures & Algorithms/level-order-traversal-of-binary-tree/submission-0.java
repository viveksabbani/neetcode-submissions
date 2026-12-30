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
    private List<List<Integer>> result = new LinkedList();
    public List<List<Integer>> levelOrder(TreeNode root) {
        if(root==null){
            return result;
        }
        Queue<TreeNode> q = new ArrayDeque();
        q.add(root);
        while(!q.isEmpty()){
            List<Integer> l = new LinkedList();
            for(int i=q.size();i>0;i--){
                TreeNode c = q.poll();
                l.add(c.val);
                if(c.left!=null)
                    q.add(c.left);
                if(c.right!=null)
                    q.add(c.right);
            }
            result.add(l);
        }
        return result;
    }
}
