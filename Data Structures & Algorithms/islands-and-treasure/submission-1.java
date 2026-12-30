// class Solution {
//     public void islandsAndTreasure(int[][] grid) {
//         int n=grid.length, m=grid[0].length;
//         boolean[][] visited = new boolean[n][m];
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 if(grid[i][j]==2147483647){
//                     DFS(grid,i,j,visited);
//                 }
//             }
//         }
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 System.out.print(visited[i][j]+" ");
//             }
//             System.out.println();
//         }
//     }

//     private int DFS(int[][] grid, int i, int j, boolean[][] visited){
//         int n=grid.length, m=grid[0].length;
//         if(i>=0 && i<n && j>=0 && j<m){
//             if(grid[i][j]==0){
//                     return 0;
//             }else if(grid[i][j]==2147483647){
//                 // visited[i][j]=true;
//                 int minVal = Math.min(Math.min(DFS(grid,i+1,j,visited),DFS(grid,i-1,j,visited)),Math.min(DFS(grid,i,j+1,visited),DFS(grid,i,j-1,visited)));
//                 minVal = (minVal==2147483647?2147483647:1+minVal);
//                 // if(minVal!=2147483647){
//                 //     // visited[i][j]=false;
//                 // }else{
//                 //     minVal+=1;
//                 //     grid[i][j]=minVal;
//                 // }
//                 grid[i][j]=minVal;
//                 return minVal;
//             }else if(grid[i][j]==-1)
//                 return 2147483647;
//             else
//                 return grid[i][j];
//         }
//         return 2147483647;
//     }
//     // private int DFS(int[][] grid, int i, int j, boolean[][] visited){
//     //     int n=grid.length, m=grid[0].length;
//     //     if(i>=0 && i<n && j>=0 && j<m){
//     //         if(!visited[i][j]){
//     //             if(grid[i][j]==0){
//     //                 return 0;
//     //             }else if(grid[i][j]==2147483647){
//     //                 visited[i][j]=true;
//     //                 int minVal = Math.min(Math.min(DFS(grid,i+1,j,visited),DFS(grid,i-1,j,visited)),Math.min(DFS(grid,i,j+1,visited),DFS(grid,i,j-1,visited)));
//     //                 // minVal = (minVal==2147483647?2147483647:1+minVal);
//     //                 if(minVal==2147483647){
//     //                     visited[i][j]=false;
//     //                 }else{
//     //                     minVal+=1;
//     //                     grid[i][j]=minVal;
//     //                 }
//     //                 return minVal;
//     //             }else
//     //                 return 2147483647;
//     //         }else{
//     //             return grid[i][j];
//     //         }
//     //     }
//     //     return 2147483647;
//     // }
// }
class Solution {
    public void islandsAndTreasure(int[][] grid) {
        // Queue<int[]> q = new LinkedList<>();
        // int m = grid.length;
        // int n = grid[0].length;
        // for (int i = 0; i < m; i++) {
        //     for (int j = 0; j < n; j++) {
        //         if (grid[i][j] == 0) q.add(new int[] { i, j });
        //     }
        // }
        // if (q.size() == 0) return;
        // int[][] dirs = { { -1, 0 }, { 0, -1 }, { 1, 0 }, { 0, 1 } };
        // while (!q.isEmpty()) {
        //     int[] cur = q.poll();
        //     int row = cur[0];
        //     int col = cur[1];
        //     for (int[] dir : dirs) {
        //         int x = row + dir[0];
        //         int y = col + dir[1];
        //         if (
        //             x >= m ||
        //             y >= n ||
        //             x < 0 ||
        //             y < 0 ||
        //             grid[x][y] != Integer.MAX_VALUE
        //         ) continue;
        //         q.add(new int[] { x, y });

        //         grid[x][y] = grid[row][col] + 1;
        //     }
        // }
        int m = grid.length, n = grid[0].length;
        Queue<int[]> queue = new LinkedList();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){
                    queue.add(new int[]{i,j});
                }
            }
        }
        while(!queue.isEmpty()){
            int[] cur = queue.remove();
            int i = cur[0], j = cur[1];
            int[][] directions = new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
            for(int[] dir: directions){
                int x = i+dir[0];
                int y = j+dir[1];
                if(x<0||x>=m||y<0||y>=n||grid[x][y]!=Integer.MAX_VALUE){
                    continue;
                }
                queue.add(new int[]{x,y});
                grid[x][y] = grid[i][j]+1;
            }
        }
    }
}
