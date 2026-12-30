class Solution {
    public int uniquePaths(int m, int n) {
        int[] row = new int[n];
        Arrays.fill(row,1);
        // for(int i=0;i<m-1;i++){
        //     int[] newRow = new int[n];
        //     Arrays.fill(newRow,1);
        //     for(int j=n-2;j>-1;j--){
        //         newRow[j] = newRow[j+1] + row[j]; 
        //     }
        //     row = newRow;
        // }
        for(int i=m-2;i>-1;i--){
            for(int j=n-2;j>-1;j--){
                row[j]+=row[j+1];
            }
        }
        return row[0];
    }
}