class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        // int result = 1;
        // for(int i=0;i<n-1;i++){
        //     int curMax = nums[i];
        //     int res = 1;
        //     for(int j=i+1;j<n;j++){
        //         if(nums[j]>nums[i]){
        //             if(nums[j]>curMax){
        //                 res++;
        //             }
        //             curMax = nums[j];
        //         }
        //     }
        //     result = Math.max(result,res);
        // }
        // return result;
        int res = 1;
        int[] dp = new int[n];
        Arrays.fill(dp,1);
        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    dp[i] = Math.max(dp[i],1+dp[j]);
                    res = Math.max(res,dp[i]);
                    // System.out.println(res);
                }
            }
        }
        return res;
    }
}