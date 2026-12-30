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
        // DP Bottom-Up
        // int res = 1;
        // int[] dp = new int[n];
        // Arrays.fill(dp,1);
        // for(int i=1;i<n;i++){
        //     for(int j=0;j<i;j++){
        //         if(nums[j]<nums[i]){
        //             dp[i] = Math.max(dp[i],1+dp[j]);
        //             res = Math.max(res,dp[i]);
        //             // System.out.println(res);
        //         }
        //     }
        // }
        // return res;
        List<Integer> dp = new ArrayList<>();
        dp.add(nums[0]);
        int result=1;
        for(int i=1;i<n;i++){
            if(nums[i]>dp.get(dp.size()-1)){
                dp.add(nums[i]);
                result++;
                continue;
            }
            int index = Collections.binarySearch(dp,nums[i]);
            if(index<0)
                index = -index-1;
            dp.set(index,nums[i]);
        }
        return result;
    }
}