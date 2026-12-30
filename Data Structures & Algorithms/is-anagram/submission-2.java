class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
            return false;
        // Map<Character,Integer> map = new HashMap();
        // for(char c: s.toCharArray()){
        //     map.put(c,map.getOrDefault(c,0)+1);
        // }
        // for(char c: t.toCharArray()){
        //     if(!map.containsKey(c)||map.get(c)==0)
        //         return false;
        //     map.put(c,map.get(c)-1);
        // }
        // for(char c: map.keySet()){
        //     if(map.get(c)!=0)
        //         return false;
        // }
        // return true;
        // for(int i=0;i<s.length();i++){
        //     map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        //     map.put(t.charAt(i),map.getOrDefault(t.charAt(i),0)-1);
        // }
        // for(int val: map.values()){
        //     if(val!=0)
        //         return false;
        // }
        // return true;
        int[] charArr = new int[26];
        for(int i=0;i<s.length();i++){
            charArr[s.charAt(i)-'a']++;
            charArr[t.charAt(i)-'a']--;
        }
        for(int i: charArr){
            if(i!=0)
                return false;
        }
        return true;
    }
}