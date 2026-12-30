class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int x = cost[0], y = cost[1], n = cost.length;
        for(int i=2;i<n;i++){
            int temp = cost[i]+Math.min(x,y);
            x=y;
            y=temp;
        }
        return Math.min(x,y);
    }
}
