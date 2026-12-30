class Solution {
    public int climbStairs(int n) {
        int x=1,y=1;
        n-=1;
        while(n-->0){
            int temp = x+y;
            y=x;
            x=temp;
        }
        return x;
    }
}