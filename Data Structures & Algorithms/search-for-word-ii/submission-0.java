class Solution {
    List<String> res;
    int[][] dir;
    boolean[][] visited;
    public List<String> findWords(char[][] board, String[] words) {
        int m = board.length, n = board[0].length;
        res = new ArrayList();
        visited = new boolean[m][n];
        dir = new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
        Trie t = new Trie();
        for(String s: words){
            t.add(s);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                Node cur = t.root;
                if(cur.arr[board[i][j]-'a']!=null){
                    StringBuilder sb = new StringBuilder();
                    sb.append(board[i][j]);
                    helper(board,i,j,cur,sb);
                }
            }
        }
        return res;
    }
    private void helper(char[][] board, int i, int j, Node cur, StringBuilder sb){
        // if(cur.arr[board[i][j]-'c']==null || cur==null)
        //     return;
        visited[i][j]=true;
        cur = cur.arr[board[i][j]-'a'];
        if(cur.isEnd){
            res.add(sb.toString());
            cur.isEnd = false;
        }
        for(int[] d: dir){
            int a = i+d[0];
            int b = j+d[1];
            if(a>=0 && a<board.length && b>=0 && b<board[0].length &&!visited[a][b]&&cur.arr[board[a][b]-'a']!=null)
                {sb.append(board[a][b]);
                helper(board,a,b,cur,sb);
                sb.deleteCharAt(sb.length()-1);}
        }
        visited[i][j]=false;
    }
}

class Node{
    boolean isEnd;
    Node[] arr;
    public Node(){
        isEnd = false;
        arr = new Node[26];
    }
}
class Trie{
    Node root;
    public Trie(){
        root = new Node();
    }
    public void add(String word){
        Node cur = this.root;
        for(char c: word.toCharArray()){
            if(cur.arr[c-'a']==null)
                cur.arr[c-'a']=new Node();
            cur = cur.arr[c-'a'];
        }
        cur.isEnd = true;
    }
}