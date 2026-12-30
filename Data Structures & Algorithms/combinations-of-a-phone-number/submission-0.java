class Solution {
    private List<String> result;
    char[][] map;
    public List<String> letterCombinations(String digits) {
        result = new ArrayList();
        if(digits.length()==0)
            return result;
        map = new char[][]{{},{},{'a','b','c'},{'d','e','f'},{'g','h','i'},{'j','k','l'},{'m','n','o'},{'p','q','r','s'},{'t','u','v'},{'w','x','y','z'}};
        helper(digits, 0, new StringBuilder());
        return result;
    }
    private void helper(String digits, int index, StringBuilder sb){
        if(index==digits.length()){
            result.add(sb.toString());
            return;
        }
        for(char c: map[digits.charAt(index)-'0']){
            sb.append(c);
            helper(digits, index+1, sb);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
