class Solution {
    public String minWindow(String s, String t) {
        if(t.length()>s.length())
            return "";
        Map<Character,Integer> map1 = new HashMap<>();
        Map<Character,Integer> map2 = new HashMap<>();
        for(int i=0;i<t.length();i++){
            map1.put(s.charAt(i),map1.getOrDefault(s.charAt(i),0)+1);
            map2.put(t.charAt(i),map2.getOrDefault(t.charAt(i),0)+1);
        }
        int[] res = {0,s.length()};
        int l=0,r=t.length();
        if(areSimilar(map1,map2))
            return s.substring(0,t.length());
        while(r<s.length()){
            map1.put(s.charAt(r),1+map1.getOrDefault(s.charAt(r),0));
            while(areSimilar(map1,map2)){
                if(r-l<res[1]-res[0]){
                    res[0]=l;
                    res[1]=r;
                }
                map1.put(s.charAt(l),map1.get(s.charAt(l))-1);
                l++;
            }
            r++;
        }
        // System.out.println("Res 0"+ res[0]+ "Res 1" + res[1]);
        return res[1]-res[0]==s.length()?"":s.substring(res[0],res[1]+1);
    }

    private boolean areSimilar(Map<Character,Integer> map1,Map<Character,Integer> map2){
        for(Map.Entry<Character,Integer> entry: map2.entrySet()){
            if(!map1.containsKey(entry.getKey())||map1.get(entry.getKey())<entry.getValue())
                return false;
        }
        return true;
    }
}