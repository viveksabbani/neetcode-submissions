class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int destination = n-1;
        for(int i=n-2;i>-1;i--){
            if(i+nums[i]>=destination)
                destination = i;
        }
        return destination == 0;
    }
}
