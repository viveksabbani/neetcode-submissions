class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new LinkedList();
        Map<String,List> map = new HashMap();
        for(String str: strs){
            int[] arr = new int[26];
            for(char c: str.toCharArray()){
                arr[c-97]+=1;
            }
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<26;i++){
                if(arr[i]!=0){
                    while(arr[i]--!=0){
                        sb.append((char)(i+97));
                    }
                }
            }
            if(!map.containsKey(sb.toString())){
                List<String> temp = new LinkedList();
                temp.add(str);
                map.put(sb.toString(),temp);
            }else{
                List<String> temp = map.get(sb.toString());
                temp.add(str);
                map.put(sb.toString(),temp);
            }
        }
        for(String str: map.keySet()){
            result.add(map.get(str));
        }
        return result;
    }
}
