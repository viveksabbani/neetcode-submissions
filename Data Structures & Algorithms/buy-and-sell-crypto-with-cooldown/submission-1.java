class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        return helper(0,1,prices,dp);
    }
    private int helper(int i, int canBuy, int[] prices, int[][] dp){
        if(i>=prices.length)
            return 0;
        if(dp[i][canBuy]!=0)
            return dp[i][canBuy];
        if(canBuy==1)
            dp[i][canBuy] = Math.max(-prices[i]+helper(i+1,0,prices,dp),helper(i+1,1,prices,dp));
        else
            dp[i][canBuy] = Math.max(prices[i]+helper(i+2,1,prices,dp),helper(i+1,0,prices,dp));
        return dp[i][canBuy];
    }
}