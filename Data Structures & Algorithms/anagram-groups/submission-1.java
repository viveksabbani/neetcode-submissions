class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        String temp;
        HashMap<String,List<String>> map = new HashMap<>();
        List<String> list = new ArrayList<>();
        for(String s: strs){
            char[] c = s.toCharArray();
            Arrays.sort(c);
            temp = String.valueOf(c);
            if(!map.containsKey(temp)){
                list =  new ArrayList<>();
            }else{
                list = map.get(temp);
            }
            list.add(s);
            map.put(temp,list);
        }
        List<List<String>> result = new ArrayList<>();
        for(String s: map.keySet()){
            result.add(map.get(s));
        }
        return result;
    }
}