class Solution {
    int[][] dp;
    public int change(int amount, int[] coins) {
        int n = coins.length;
        dp = new int[n][amount+1];
        for(int[] arr: dp)
            Arrays.fill(arr,-1);
        return helper(amount,0,coins);
    }
    private int helper(int amount, int i, int[] coins){
        if(amount==0)
            return 1;
        if(amount<0 || i>=coins.length)
            return 0;
        if(dp[i][amount]!=-1)
            return dp[i][amount];
        dp[i][amount] = helper(amount-coins[i],i,coins)+helper(amount,i+1,coins);
        return dp[i][amount];
    }
}
