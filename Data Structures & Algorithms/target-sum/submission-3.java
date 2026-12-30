class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        Map<Integer,Integer> prev = new HashMap();
        prev.put(0,1);
        for(int i=0;i<n;i++){
            Map<Integer,Integer> cur = new HashMap();
            for(Map.Entry<Integer,Integer> entry: prev.entrySet()){
                int total = entry.getKey();
                int count = entry.getValue();
                cur.put(total+nums[i],cur.getOrDefault(total+nums[i],0)+count);
                cur.put(total-nums[i],cur.getOrDefault(total-nums[i],0)+count);
                // dp[i+1].put(total+nums[i],dp[i+1].getOrDefault(total+nums[i],0)+count);
                // dp[i+1].put(total-nums[i],dp[i+1].getOrDefault(total-nums[i],0)+count);
            }
            prev = cur;
        }
        return prev.getOrDefault(target,0);
    }
}
