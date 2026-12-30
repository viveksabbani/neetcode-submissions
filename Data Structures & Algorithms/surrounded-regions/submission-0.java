class Solution {
    public void solve(char[][] board) {
        int m = board.length, n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        for(int i=0;i<n;i++){
            dfs(0,i,visited,board);
            dfs(m-1,i,visited,board);
        }
        for(int i=0;i<m;i++){
            dfs(i,0,visited,board);
            dfs(i,n-1,visited,board);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='O'&&!visited[i][j])
                    board[i][j]='X';
            }
        }
    }

    private void dfs(int row, int col, boolean[][] visited, char[][] board){
        int m = board.length, n = board[0].length;
        if(row<0||row==m||col<0||col==n||visited[row][col]||board[row][col]=='X')
            return;
        visited[row][col]=true;
        dfs(row-1,col,visited,board);
        dfs(row+1,col,visited,board);
        dfs(row,col-1,visited,board);
        dfs(row,col+1,visited,board);
    }
}
