class Solution {
    private List<List<String>> result;
    public List<List<String>> partition(String s) {
         result = new ArrayList();
        // for(int i=0;i<s.length();i++){
        //     List<String> part = new ArrayList();
        //     // if(i>0 && s.charAt(i-1)==s.charAt(i))
        //     //     continue;
        //     for(int j=i;j<s.length();j++){
        //         if(isPalindrome(s,i,j))
        //             part.add(s.substring(i,j+1));
        //     }
        //     result.add(part);
        // }
        helper(s,0,new ArrayList());
        return result;
    }

    private void helper(String s, int index, List<String> cur){
        if(index==s.length()){
            result.add(new ArrayList(cur));
            return;
        }
        for(int i=index;i<s.length();i++){
            if(isPalindrome(s,index,i)){
                cur.add(s.substring(index,i+1));
                helper(s,i+1,cur);
                cur.remove(cur.size()-1);
            }
        }
    }
    private boolean isPalindrome(String s, int i, int j){
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
}
