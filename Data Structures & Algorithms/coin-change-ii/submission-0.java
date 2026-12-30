// class Solution {
//     public int change(int amount, int[] coins) {
//         int n = coins.length;
//         int[][] dp = new int[n][amount+1];
//         for(int i=0;i<n;i++){
//             Arrays.fill(dp[i],-1);
//         }
//         return helper(0,coins,dp,amount);
//     }
//     private int helper(int i, int[] coins, int[][] dp, int amount){
//         if(amount==0)
//             return 1;
//         if(i==coins.length || amount<0)
//             return 0;
//         if(dp[i][amount]!=-1)
//             return dp[i][amount];
//         dp[i][amount]=helper(i,coins,dp,amount-coins[i])+helper(i+1,coins,dp,amount);
//         return dp[i][amount];
//     }
// }

// public class Solution {
//     public int change(int amount, int[] coins) {
//         int n = coins.length;
//         Arrays.sort(coins);
//         int[][] dp = new int[n + 1][amount + 1];

//         for (int i = 0; i <= n; i++) {
//             dp[i][0] = 1;
//         }

//         for (int i = n - 1; i >= 0; i--) {
//             for (int a = 0; a <= amount; a++) {
//                 if (a >= coins[i]) {
//                     dp[i][a] = dp[i + 1][a];
//                     dp[i][a] += dp[i][a - coins[i]];
//                 }
//             }
//         }

//         return dp[0][amount];
//     }
// }

// public class Solution {
//     public int change(int amount, int[] coins) {
//         int[] dp = new int[amount + 1]; 
//         dp[0] = 1;
//         for (int i = coins.length - 1; i >= 0; i--)
//             for (int a = 1; a <= amount; a++) 
//                 dp[a] = dp[a] + (coins[i] <= a ? dp[a - coins[i]] : 0);
//         return dp[amount]; 
//     }
// }

public class Solution {
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        
        for (int coin : coins) {
            for (int j = coin; j <= amount; j++) {
                dp[j] += dp[j - coin];
            }
        }
        
        return dp[amount];
    }
}