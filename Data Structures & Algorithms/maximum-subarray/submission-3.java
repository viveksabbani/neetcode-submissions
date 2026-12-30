class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int res=nums[0];
        int curSum=nums[0];
        for(int i=1;i<n;i++){
            if(curSum<0)
                curSum=0;
            curSum+=nums[i];
            res = Math.max(res,curSum);
        }
        return res;
    }
}
