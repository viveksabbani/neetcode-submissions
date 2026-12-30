class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        if(Integer.valueOf(s.substring(0,1))==0)
            return 0;
        // int[] dp = new int[n+1];
        // Arrays.fill(dp,0);
        // dp[0]=1;
        // dp[1]=1;
        int x=1,y=1;
        for(int i=2;i<=n;i++){
            int cur=0;
            if(Integer.valueOf(s.substring(i-1,i))!=0){
                cur+=y;
            }
                // dp[i]+=dp[i-1];
            // else
            //     dp[i-1]-=1;
            int val = Integer.valueOf(s.substring(i-2,i));
            if(val>=10&&val<=26)
                // dp[i]+=dp[i-2];
                cur+=x;
            x = y;
            y = cur;
        }
        // return dp[n];
        return y;
    }
}