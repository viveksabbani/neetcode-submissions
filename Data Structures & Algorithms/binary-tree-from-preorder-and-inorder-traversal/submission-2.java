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
    Map<Integer,Integer> map;
    int preIdx=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = inorder.length;
        map = new HashMap();
        for(int i=0;i<n;i++)
            map.put(inorder[i],i);
        return dfs(preorder,0,n-1);
    }
    private TreeNode dfs(int[] preorder, int l, int r){
        if(l>r) 
            return null;
        TreeNode root = new TreeNode(preorder[preIdx++]);
        int mid = map.get(root.val);
        root.left = dfs(preorder, l, mid-1);
        root.right = dfs(preorder, mid+1,r);
        return root;
    }
}
