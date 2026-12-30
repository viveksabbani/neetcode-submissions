class Solution {
    public int lengthOfLongestSubstring(String s) {
        int result = 0;
        Map<Character,Integer> map = new HashMap();
        int i=0,j=0,n=s.length();
        while(j<n){
            if(map.containsKey(s.charAt(j))){
                if(map.get(s.charAt(j))>=i){
                    i = map.get(s.charAt(j))+1;
                }
            }
            map.put(s.charAt(j),j);
            result = Math.max(result,j-i+1);
            j++;
        }
        return result;
    }
}
