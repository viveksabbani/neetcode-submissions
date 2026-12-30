class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length, n = heights[0].length;
        // Set<Integer> pacificVisited = new HashSet<>();
        // Set<Integer> atlanticVisited = new HashSet<>();
        boolean[][] pacificVisited = new boolean[m][n];
        boolean[][] atlanticVisited = new boolean[m][n];
        for(int i=0;i<n;i++){
            dfs(0,i,pacificVisited,heights[0][i],heights);
            dfs(m-1,i,atlanticVisited,heights[m-1][i],heights);
        }
        for(int j=0;j<m;j++){
            dfs(j,0,pacificVisited,heights[j][0],heights);
            dfs(j,n-1,atlanticVisited,heights[j][n-1],heights);
        }
        List<List<Integer>> result = new ArrayList<>();
        // for(Integer key: pacificVisited){
        //     if(atlanticVisited.contains(key))
        //         // result.add(Arrays.stream(str.split(",")).map(Integer::parseInt).collect(Collectors.toList()));
        //         result.add(Arrays.asList(key/n,key%n));
        // }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(pacificVisited[i][j]&&atlanticVisited[i][j])
                    result.add(Arrays.asList(i,j));
            }
        }
        // System.out.println(pacificVisited.size());
        return result;
    }
    private void dfs(int row, int col, boolean[][] visited,int height, int[][] heights){
        int m = heights.length, n = heights[0].length;
        if(row<0||row==m||col<0||col==n||heights[row][col]<height||visited[row][col])
            return;
        visited[row][col]=true;
        dfs(row-1,col,visited,heights[row][col],heights);
        dfs(row+1,col,visited,heights[row][col],heights);
        dfs(row,col-1,visited,heights[row][col],heights);
        dfs(row,col+1,visited,heights[row][col],heights);
    }
    // private void dfs(int row, int col, Set<Integer> visited,int height, int[][] heights){
    //     int m = heights.length, n = heights[0].length;
    //     if(visited.contains(row*n+col)||row<0||row==m||col<0||col==n||heights[row][col]<height)
    //         return;
    //     visited.add(row*n+col);
    //     dfs(row-1,col,visited,heights[row][col],heights);
    //     dfs(row+1,col,visited,heights[row][col],heights);
    //     dfs(row,col-1,visited,heights[row][col],heights);
    //     dfs(row,col+1,visited,heights[row][col],heights);
    // }
}