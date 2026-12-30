class Solution {
    Map<Integer, Integer> map;
    int preIdx=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        map = new HashMap();
        for(int i=0;i<inorder.length;i++)
            map.put(inorder[i],i);
        return helper(preorder,0,preorder.length-1);
    }
    private TreeNode helper(int[] preorder, int l, int r){
        if(l>r)
            return null;
        int rootVal = preorder[preIdx++];
        TreeNode root = new TreeNode(rootVal);
        int mid = map.get(rootVal);
        root.left = helper(preorder,l,mid-1);
        root.right = helper(preorder,mid+1,r);
        return root;
    }
}