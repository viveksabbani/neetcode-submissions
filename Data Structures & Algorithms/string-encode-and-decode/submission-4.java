class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str: strs){
            sb.append(str.length());
            sb.append('#');
            sb.append(str);
        }
       return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new LinkedList();
        int i=0;
        while(i<str.length()){
            int start = i;
            while(str.charAt(i)!='#'){
                i++;
            }
            int length = Integer.valueOf(str.substring(start,i));
            result.add(str.substring(i+1,i+1+length));
            i=i+1+length;
        }
        return result;
    }
}
