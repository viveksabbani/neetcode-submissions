class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int jumps=0;
        // int j=0, goal=n-1;
        // while(goal!=0){
        //     while(j+nums[j]<goal){
        //         j++;
        //     }
        //     goal = j;
        //     jumps++;
        //     j=0;
        // }
        //Alternative approach:
        int l=0,r=0;
        int maxJump=0;
        while(r<n-1){
            for(int i=l;i<=r;i++){
                maxJump = Math.max(maxJump,i+nums[i]);
            }
            l=r+1;
            r=maxJump;
            jumps++;        
        }
        return jumps;
        // return prev!=goal?jump+1:jump;
    }
}
