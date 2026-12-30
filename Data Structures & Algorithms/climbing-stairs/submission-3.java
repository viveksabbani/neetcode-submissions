class Solution {
    public int climbStairs(int n) {
        int a = 1, b = 2;
        if(n<3)
            return n;
        int cur=0;
        while(n-->2){
            cur = a+b;
            a=cur-a;
            b=cur;
        }
        return cur;
    }
}
