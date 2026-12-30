class Solution {
    public double myPow(double x, int n) {
        // if(n==0)
        //     return 1;
        // if(n==1)
        //     return x;
        return n>0?helper(x,n):(double)1/helper(x,n);
    }
    private double helper(double x, int n){
        if(n==0)
            return 1;
        double halfValue = helper(x,n/2);
        return n%2==0?halfValue*halfValue:x*halfValue*halfValue;
    }
}