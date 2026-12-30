class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int i=2;
        while(i<n){
            cost[i]+=Math.min(cost[i-1],cost[i-2]);
            i++;
        }
        return Math.min(cost[n-1],cost[n-2]);
    }
}
