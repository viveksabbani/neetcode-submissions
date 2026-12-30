class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int area = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    area=Math.max(area,DFS(grid,i,j));
                }
            }
        }
        return area;
    }

    // private int BFS(int[][] grid, int i, int j){
    //     int area = 1;
    //     int n = grid.length;
    //     int m = grid[0].length;
    //     int[][] directions = new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
    //     Queue<int[]> queue = new LinkedList<int[]>();
    //     queue.add(new int[]{i,j});
    //     grid[i][j] = 0;
    //     while(!queue.isEmpty()){
    //         int[] d = queue.remove();
    //         // grid[d[0]][d[1]] = 0;
    //         for(int[] direction: directions){
    //             int x = direction[0]+d[0];
    //             int y = direction[1]+d[1];
    //             if(x>=0&&x<n&&y>=0&&y<m&&grid[x][y]!=0){
    //                 queue.add(new int[]{x,y});
    //                 grid[x][y] = 0;
    //                 area+=1;
    //             }
    //         }
    //     }
    //     return area;
    // }

    private int DFS(int[][] grid, int i, int j){
        int n = grid.length;
        int m = grid[0].length;
        if(i<0||i>=n||j<0||j>=m||grid[i][j]==0)
            return 0;
        grid[i][j] = 0;
        return 1+DFS(grid,i-1,j)+DFS(grid,i+1,j)+DFS(grid,i,j-1)+DFS(grid,i,j+1);
    }
}