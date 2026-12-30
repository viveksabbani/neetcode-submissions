class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> set;
        for(int r=0;r<9;r++){
            set = new HashSet();
            for(int c=0;c<9;c++){
                if(board[r][c]!='.'){
                    if(set.contains(board[r][c]))
                        return false;
                    set.add(board[r][c]);
                }
            }
        }

        for(int c=0;c<9;c++){
            set = new HashSet();
            for(int r=0;r<9;r++){
                if(board[r][c]!='.'){
                    if(set.contains(board[r][c]))
                        return false;
                    set.add(board[r][c]);
                }
            }
        }

        for(int s=0;s<9;s++){
            set = new HashSet();
            for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                    int r = (s/3)*3+i;
                    int c = (s%3)*3+j;
                    if(board[r][c]!='.'){
                        if(set.contains(board[r][c]))
                            return false;
                        set.add(board[r][c]);
                    }
                }
            }
        }
        return true;
    }
}
