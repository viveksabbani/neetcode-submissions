class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        // if(n==1)
        //     return nums[0];
        int noRob = 0, rob = 0;
        for(int i=0;i<n;i++){
            int temp = nums[i]+noRob;
            noRob=rob;
            if(temp>rob){
                rob = temp;
            }
        }
        return Math.max(noRob,rob);
    }
}
