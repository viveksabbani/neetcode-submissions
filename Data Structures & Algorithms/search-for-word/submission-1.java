class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(isValid(board,i,j,visited,0,word))
                    return true;
            }
        }
        return false;
    }
    private boolean isValid(char[][] board, int i, int j, boolean[][] visited, int index, String word){
        if(index==word.length())
            return true;
        if(i<0 || i>=board.length || j<0 || j>=board[0].length || board[i][j]!=word.charAt(index) || visited[i][j])
            return false;
        visited[i][j]=true;
        boolean result = isValid(board,i+1,j,visited,index+1,word) ||isValid(board,i-1,j,visited,index+1,word) || isValid(board,i,j+1,visited,index+1,word) || isValid(board,i,j-1,visited,index+1,word);
        visited[i][j]=false;
        return result;
    }
}