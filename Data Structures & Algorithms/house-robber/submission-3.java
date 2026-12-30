class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1)
            return nums[0];
        int noRob = nums[0], rob = Math.max(noRob,nums[1]);
        for(int i=2;i<n;i++){
            int temp = nums[i]+noRob;
            noRob=rob;
            if(temp>rob){
                rob = temp;
            }
        }
        return Math.max(noRob,rob);
    }
}
