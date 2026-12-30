class Solution {
    boolean[][] dp;
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum=0;
        for(int num: nums)
            sum+=num;
        if(sum%2==1)
            return false;
        dp = new boolean[n+1][sum/2+1];
        return helper(0,nums,sum/2);
    }
    private boolean helper(int i, int[] nums, int target){
        if(target==0)
            return true;
        if(i>=nums.length || target<0)
            return false;
        if(dp[i][target])
            return true;
        dp[i][target] = helper(i+1,nums,target-nums[i])||helper(i+1,nums,target);
        return dp[i][target];
    }
}
