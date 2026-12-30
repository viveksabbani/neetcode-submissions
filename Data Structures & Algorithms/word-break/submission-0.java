class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        boolean[] dp = new boolean[n+1];
        dp[0] = true;
        // Set<String> set = new HashSet<>(wordDict);
        // for(int i=1;i<=n;i++){
        //     for(int j=0;j<i;j++){
        //         if(dp[j]&&set.contains(s.substring(j,i))){
        //             dp[i] = true;
        //             break;
        //         }
        //     }
        // }
        for(int i=1;i<=n;i++){
            for(String str: wordDict){
                int start = i-str.length();
                if(start>=0 && dp[start] && s.substring(start,i).equals(str)){
                    dp[i]=true;
                    break;
                }
            }
        }
        // for(boolean b: dp)
        //     System.out.print(b+" ");
        return dp[n];
    }
}

