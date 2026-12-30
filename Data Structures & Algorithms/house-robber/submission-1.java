class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int i = 0;
        int rob = 0, noRob =0;
        while(i<n){
            int cur = Math.max(noRob+nums[i],rob);
            noRob = rob;
            rob = cur;
            i++;
        }
        return rob;
    }
}
