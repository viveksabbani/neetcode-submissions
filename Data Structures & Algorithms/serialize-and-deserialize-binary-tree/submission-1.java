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

    private TreeNode bfsDeserialize(String data){
        String[] arr = data.split(",");
        if(arr[0].equals("n"))
            return null;
        TreeNode node = new TreeNode(Integer.valueOf(arr[0]));
        Queue<TreeNode> q = new LinkedList();
        q.add(node);
        int i=1;
        while(!q.isEmpty()){
            TreeNode cur = q.remove();
            if(!arr[i].equals("n")){
                cur.left = new TreeNode(Integer.valueOf(arr[i]));
                q.add(cur.left);
            }
            i++;
            if(!arr[i].equals("n")){
                cur.right = new TreeNode(Integer.valueOf(arr[i]));
                q.add(cur.right);
            }
            i++;
        }
        return node;
    }
}
