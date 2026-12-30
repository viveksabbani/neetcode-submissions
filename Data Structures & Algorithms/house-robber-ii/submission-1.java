class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1)
            return nums[0];
        return Math.max(helper(nums,0,n-2),helper(nums,1,n-1));
    }
    private int helper(int[] nums, int start, int end){
        int rob=0,noRob=0;
        while(start<=end){
            int cur = Math.max(nums[start]+noRob,rob);
            noRob=rob;
            rob=cur;
            start++;
        }
        return rob;
    }
}
