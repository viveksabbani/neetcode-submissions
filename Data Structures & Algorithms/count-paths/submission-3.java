class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp,1);
        for(int i=m-2;i>-1;i--){
            // int[] cur = new int[n+1];
            for(int j=n-2;j>-1;j--){
                dp[j]+=dp[j+1];
            }
            // prev = cur;
        }
        return dp[0];
    }
}
