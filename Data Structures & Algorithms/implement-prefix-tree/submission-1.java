class Node{
    // private char val;
    boolean isEnd;
    Node[] nodeArr;
    public Node(){
        isEnd = false;
        nodeArr = new Node[26];
    }
    // public Node[] getNodeArr(){
    //     return nodeArr;
    // }
}
class PrefixTree {
    private Node root;
    public PrefixTree() {
        root = new Node();
    }
    
    public void insert(String word) {
        Node cur = this.root;
        for(char c: word.toCharArray()){
            if(cur.nodeArr[c-'a']==null){
                cur.nodeArr[c-'a'] = new Node();
            }
            cur = cur.nodeArr[c-'a']; 
        }
        cur.isEnd = true;
    }
    
    public boolean search(String word) {
        Node cur = this.root;
        for(char c: word.toCharArray()){
            if(cur.nodeArr[c-'a']==null)
                return false;
            cur = cur.nodeArr[c-'a'];
        }
        return cur.isEnd;
    }
    
    public boolean startsWith(String prefix) {
        Node cur = this.root;
        for(char c: prefix.toCharArray()){
            if(cur.nodeArr[c-'a']==null)
                return false;
            cur = cur.nodeArr[c-'a'];
        }
        return true;
    }
}
/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */