/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null)
            return node;
        Queue<Node> q = new LinkedList();
        Map<Node,Node> map = new HashMap();
        map.put(node,new Node(node.val));
        q.add(node);
        while(!q.isEmpty()){
            int size = q.size();
            while(size-->0){
                Node cur = q.remove();
                for(Node n: cur.neighbors){
                    if(!map.containsKey(n)){
                        q.add(n);
                        map.put(n,new Node(n.val));
                        // map.get(n).neighbors.add(map.get(cur));
                    }
                    map.get(cur).neighbors.add(map.get(n));
                }
            }
        }
        return map.get(node);
    }
}