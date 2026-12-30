class Solution {
    Boolean[][] dp;
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length(), n = s2.length();
        if(m+n!=s3.length())
            return false;
        dp = new Boolean[m][n];
        return helper(0,0,s1,s2,s3);
    }
    private boolean helper(int i, int j, String s1, String s2, String s3){
        if(i==s1.length() && j==s2.length())
            return true;
        if(i==s1.length())
            return s2.substring(j).equals(s3.substring(i+j));
        if(j==s2.length())
            return s1.substring(i).equals(s3.substring(i+j));
        if(dp[i][j]!=null)
            return dp[i][j];
        dp[i][j]=false;
        if(s1.charAt(i)==s3.charAt(i+j))
            dp[i][j]=helper(i+1,j,s1,s2,s3);
        if(s2.charAt(j)==s3.charAt(i+j) && dp[i][j]!=true)
            dp[i][j] = helper(i,j+1,s1,s2,s3);
        
        return dp[i][j];
        
    }
}
