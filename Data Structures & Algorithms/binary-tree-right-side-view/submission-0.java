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
    //     Queue<TreeNode> q = new LinkedList();
    //     Deque<TreeNode> dq = new LinkedList();
    //     List<Integer> result = new LinkedList();
    //     if(root!=null){
    //         q.add(root);
    //         while(!q.isEmpty()){
    //             TreeNode node = q.poll();
    //             if(node.left!=null){
    //                 dq.add(node.left);
    //             }
    //             if(node.right!=null){
    //                 dq.add(node.right);
    //             }
    //             if(q.size()==0){
    //                 result.add(node.val);
    //                 while(dq.size()!=0){
    //                     q.add(dq.poll());
    //                 }
    //             }
    //             // result.add(q.peekLast());
    //         }    
    //     }
    //     return result;
    //Using single queue
        Queue<TreeNode> q = new LinkedList();
        List<Integer> result = new LinkedList();
        if(root!=null){
            q.add(root);
            while(!q.isEmpty()){
                int size = q.size();
                while(size>0){
                    TreeNode node = q.poll();
                    if(size==1){
                        result.add(node.val);
                    }
                    if(node.left!=null){
                        q.add(node.left);
                    }
                    if(node.right!=null){
                        q.add(node.right);
                    }
                    size--;
                }
            }
        }
        return result;
    }
}
