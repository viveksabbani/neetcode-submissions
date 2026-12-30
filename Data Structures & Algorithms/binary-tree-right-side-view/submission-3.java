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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new LinkedList();
        Queue<TreeNode> q = new LinkedList();
        if(root!=null)
            q.add(root);
        while(!q.isEmpty()){
            int size = q.size();
            res.add(q.peek().val);
            while(size-->0){
                TreeNode cur = q.poll();
                if(cur.right!=null)
                    q.add(cur.right);
                if(cur.left!=null)
                    q.add(cur.left);
            }
        }
        return res;
    }
    // private List<Integer> helper(TreeNode root, List<Integer> res){
    //     if(root==null)
    //         return res;
    //     res.add(root.val);
    //     return helper(root.right,res);
    // }
}
