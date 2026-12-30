class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int time=0;
        Queue<int[]> q = new LinkedList();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
            }
        }
        while(!q.isEmpty()){
            int[][] directions = new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
            int size = q.size();
            while(size-->0){
                int[] cur = q.remove();
                for(int[] dir: directions){
                    int x = cur[0]+dir[0];
                    int y = cur[1]+dir[1];
                    if(x>=0&&x<m&&y>=0&&y<n&&grid[x][y]==1){
                        q.add(new int[]{x,y});
                        grid[x][y]=2;
                    }
                }
            }
            time++;
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    // System.out.print(grid[i][j]+ " ");
                    return -1;
                }
                // System.out.println();
            }
        }
        return time==0?time:time-1;
    }
}