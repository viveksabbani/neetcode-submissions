class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int res=0;
        Queue<int[]> q = new LinkedList();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1')
                    res+=BFS(i,j,grid);
            }
        }
        return res;
    }
    private int BFS(int i, int j, char[][] grid){
        Queue<int[]> q = new LinkedList();
        q.add(new int[]{i,j});
        int[][] dir = new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
        while(!q.isEmpty()){
            int size = q.size();
            while(size-->0){
                int[] cur = q.remove();
                grid[cur[0]][cur[1]]='0';
                for(int[] d: dir){
                    int a = cur[0]+d[0];
                    int b = cur[1]+d[1];
                    if(a>=0 && a<grid.length && b>=0 && b<grid[0].length && grid[a][b]=='1')
                        q.add(new int[]{a,b});
                }
            }
        }
        return 1;
    }
}
