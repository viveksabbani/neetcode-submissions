class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1)
            return nums[0];
        return Math.max(nums[0],Math.max(helper(nums,0,n-2),helper(nums,1,n-1)));
    }

    private static int helper(int[] nums, int start, int end){
        if(start>end)
            return nums[start];
        int rob=0,noRob=0;
        for(int i=start;i<=end;i++){
            int temp = nums[i]+noRob;
            noRob = rob;
            if(temp>rob)
                rob = temp;
        }
        return Math.max(rob,noRob);
    }
}