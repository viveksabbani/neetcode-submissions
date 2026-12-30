class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int maxSum = nums[0];
        int cur=nums[0];
        for(int i=1;i<n;i++){
            cur=Math.max(cur+nums[i],nums[i]);
            maxSum = Math.max(maxSum, cur);
            // System.out.println("Cur: "+cur+", MaxSum: "+maxSum);
        }
        return maxSum;
    }
}