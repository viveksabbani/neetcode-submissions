class Solution {
    private boolean[] col;
    private boolean[] down;
    private boolean[] up;
    private List<List<String>> res;
    private int N;
    private char[][] chessBoard;

    public List<List<String>> solveNQueens(int n) {
        N = n;
        col=new boolean[n];      
        down=new boolean[2*n];      
        up=new boolean[2*n];      
        res = new ArrayList();
        chessBoard = new char[n][n];
        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                chessBoard[i][j]='.';
        // System.out.println("Test");
        helper(0);
        return res;
    }

    private void helper(int r){
        if(r==N){
            List<String> list = new ArrayList();
            for(char[] row: chessBoard)
                list.add(new String(row));
            res.add(list);
            return;
        }
        for(int c=0;c<N;c++){
            if(col[c] || down[N+r-c] || up[r+c]){
                if(c==N-1)
                    return;
                continue;
            }
            chessBoard[r][c]='Q';
            // cur.add(new String(chessRow));
            col[c]=true;
            down[N+r-c]=true;
            up[r+c]=true;
            // System.out.println("R: "+r+", C: "+c+", String: "+cur.get(cur.size()-1));
            helper(r+1);
            chessBoard[r][c]='.';
            col[c]=false;
            down[N+r-c]=false;
            up[r+c]=false;
            // cur.remove(cur.size()-1);
        }
    }
}
