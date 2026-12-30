class Solution {
    public int numDecodings(String s) {
        Map<Integer,Integer> dp = new HashMap<>();
        dp.put(s.length(),1);
        return helper(0,s,dp);
    }

    private int helper(int i, String s, Map<Integer,Integer> dp){
        if(dp.containsKey(i))
            return dp.get(i);
        if(s.charAt(i)=='0')
            return 0;
        int res = helper(i+1,s,dp);
        if((i<s.length()-1) && (s.charAt(i)=='1' || s.charAt(i)=='2' && s.charAt(i+1)<'7')){
            res+=helper(i+2,s,dp);
        }
        dp.put(i,res);
        return res;
    }
}
