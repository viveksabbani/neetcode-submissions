class Solution {
    int[][] dp;
    int totalSum;
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        totalSum=0;
        for(int num: nums)
            totalSum+=num;
        dp = new int[n][2*totalSum+1];
        for(int[] cur: dp)
            Arrays.fill(cur,Integer.MIN_VALUE);
        return helper(0,0,nums,target);
    }
    private int helper(int i, int curSum, int[] nums, int target){
        if(i==nums.length)
            return curSum==target?1:0;
        if(dp[i][curSum+totalSum]!=Integer.MIN_VALUE)
            return dp[i][curSum+totalSum];
        dp[i][curSum+totalSum] = helper(i+1,curSum+nums[i],nums,target)+helper(i+1,curSum-nums[i],nums,target);
        return dp[i][curSum+totalSum];
    }
}
