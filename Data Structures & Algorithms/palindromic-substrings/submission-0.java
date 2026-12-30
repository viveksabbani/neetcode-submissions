class Solution {
    public int countSubstrings(String s) {
        int result=0;
        Map<String,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            result+=(isPalindrome(s,i,i,map)+isPalindrome(s,i,i+1,map));
        }
        // int result = 0;
        // for(String str: map.keySet())
        //     result+=map.get(str);
        return result;
    }

    private int isPalindrome(String s, int left, int right, Map<String,Integer> map){
        int result=0;
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            // System.out.println(s.substring(left,right+1));
            // map.put(s.substring(left,right+1),map.getOrDefault(s.substring(left,right+1),0)+1);
            result++;
            left--;
            right++;
        }
        return result;
        // String cur = s.substring(left+1,right);
        // // System.out.println(cur);
        // map.put(cur,map.getOrDefault(cur,0)+1);
    }
}