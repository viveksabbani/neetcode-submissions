class Solution {
    int m,n;
    int[][] g;
    int[][] dir = new int[][]{{-1,0},{1,0},{0,1},{0,-1}};
    public void islandsAndTreasure(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        g=grid;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0)
                    dfs(i,j);
            }
        }
    }
    private void dfs(int i, int j){
        for(int[] d: dir){
            int a = i+d[0];
            int b = j+d[1];
            if(a>=0 && a<m && b>=0 && b<n && g[a][b]!=0 && g[a][b]!=-1 && g[a][b]>1+g[i][j]){
                g[a][b]=1+g[i][j];
                dfs(a,b);
            }
        }
    }
}
