class Node{
    boolean isEnd;
    Node[] nArr;
    public Node(){
        isEnd = false;
        nArr = new Node[26];
    }
}
class WordDictionary {
    Node root;
    public WordDictionary() {
        root = new Node();
    }
    
    public void addWord(String word) {
        Node cur = this.root;
        for(char c: word.toCharArray()){
            if(cur.nArr[c-'a']==null){
                cur.nArr[c-'a']=new Node();
            }
            cur = cur.nArr[c-'a'];
        }
        cur.isEnd = true;
    }
    
    public boolean search(String word) {
        return helper(word,0,this.root);
    }
    private boolean helper(String word, int i, Node cur){
        if(i==word.length())
            return cur.isEnd;
        char c = word.charAt(i);
        boolean res = false;
        if(c=='.'){
            for(Node node: cur.nArr)
                if(node!=null)
                    res=res || helper(word,i+1,node);
            // return res;
        }else{
            if(cur.nArr[c-'a']!=null)
                res = helper(word,i+1,cur.nArr[c-'a']);
        }
        return res;
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */