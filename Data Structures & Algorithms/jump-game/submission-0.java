class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        // if(n==1)
        //     return true;
        // boolean [] dp = new boolean[n];
        // dp[n-1] = true;
        // for(int i=n-2;i>=0;i--){
        //     int max_jump = Math.min(i+nums[i],n-1);
        //     for(int j=i+1;j<=max_jump;j++){
        //         if(dp[j]){
        //             dp[i]=true;
        //             break;
        //         }
        //     }
        // }
        // return dp[0];
        int goal = n-1;
        for(int i=n-2;i>=0;i--){
            if(i+nums[i]>=goal)
                goal = i;
        }
        return goal==0;
    }
}