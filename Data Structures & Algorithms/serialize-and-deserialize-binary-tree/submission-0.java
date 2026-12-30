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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        dfsSerialize(root,sb);
        System.out.println(sb.toString());
        return sb.toString();
    }
    private void dfsSerialize(TreeNode root, StringBuilder sb){
        if(root==null){
            sb.append("n,");
            return;
        }
        sb.append(root.val).append(",");
        dfsSerialize(root.left, sb);
        dfsSerialize(root.right, sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        int[] i = {0};
        return dfsDeserialize(arr,i);
        // return new TreeNode(0);
    }
    private TreeNode dfsDeserialize(String[] arr, int[] i){
        if(arr[i[0]].equals("n")){
            i[0]++;
            return null;
        }
        TreeNode cur = new TreeNode(Integer.parseInt(arr[i[0]]));
        i[0]++;
        cur.left = dfsDeserialize(arr,i);
        cur.right = dfsDeserialize(arr,i);
        return cur;
    }
}
