class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n+1];
        int x = 1;
        for(int i=1;i<=n;i++){
            if(x*2==i)
                x=i;
            res[i] = res[i-x]+1;
        }
        return res;
    }
}