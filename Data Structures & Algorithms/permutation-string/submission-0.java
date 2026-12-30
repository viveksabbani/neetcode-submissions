class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length())
            return false;
        Map<Character,Integer> map1 = new HashMap<>();
        Map<Character,Integer> map2 = new HashMap<>();
        for(int i=0;i<s1.length();i++){
            map1.put(s1.charAt(i),map1.getOrDefault(s1.charAt(i),0)+1);
            map2.put(s2.charAt(i),map2.getOrDefault(s2.charAt(i),0)+1);
        }
        // if(isValid(map1,map2))
        //     return true;
        if(map1.equals(map2))
                return true;
        int i=0, j=s1.length();
        while(j<s2.length()){
            map2.put(s2.charAt(i),map2.get(s2.charAt(i))-1);
            if(map2.get(s2.charAt(i))==0)
                map2.remove(s2.charAt(i));
            map2.put(s2.charAt(j),map2.getOrDefault(s2.charAt(j),0)+1);
            // if(isValid(map1,map2))
            //     return true;
            if(map1.equals(map2))
                return true;
            i++;
            j++;
        }
        return false;
    }

    private boolean isValid(Map<Character,Integer> map1, Map<Character,Integer> map2){
        // System.out.println("Map1 size: "+map1.size()+", Map2 size: "+map2.size());
        for(Map.Entry<Character,Integer> entry: map1.entrySet()){
            if(map2.containsKey(entry.getKey()) && entry.getValue()==map2.get(entry.getKey()))
                continue;
            else
                return false;
        }
        return true;
    }
}