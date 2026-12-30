class Solution {
    public int lengthOfLongestSubstring(String s) {
        // int result = 0;
        // Map<Character,Integer> map = new HashMap();
        // int i=0,j=0,n=s.length();
        // while(j<n){
        //     if(map.containsKey(s.charAt(j))){
        //         if(map.get(s.charAt(j))>=i){
        //             i = map.get(s.charAt(j))+1;
        //         }
        //     }
        //     map.put(s.charAt(j),j);
        //     result = Math.max(result,j-i+1);
        //     j++;
        // }
        // return result;
        // Using two pointer technique
        int i=0,j=0;
        int length = 0;
        Set<Character> set = new HashSet();
        while(j<s.length()){
            // if(!set.contains(s.charAt(j))){
            //     set.add(s.charAt(j));
            //     j++;
            // }
            if(set.contains(s.charAt(j))){
                while(set.contains(s.charAt(j))){
                    set.remove(s.charAt(i));
                    i++;
                }
            }
            set.add(s.charAt(j));
            length = Math.max(length,j-i+1);
            j++;
        }
        return length;
    }
}
