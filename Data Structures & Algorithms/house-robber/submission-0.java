class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int rob=0, noRob=0;
        for(int i=0;i<n;i++){
            int temp = nums[i]+noRob;
            noRob = rob;
            if(temp>rob){
                rob = temp;
            }
        }
        return Math.max(rob,noRob);
    }
}