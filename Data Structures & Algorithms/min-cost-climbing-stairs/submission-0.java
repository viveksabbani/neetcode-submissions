class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int x = cost[n-2], y = cost[n-1];
        n-=2;
        while(n-->0){
            int temp = cost[n]+Math.min(x,y);
            y = x;
            x = temp;
        }
        return Math.min(x,y);
    }
}