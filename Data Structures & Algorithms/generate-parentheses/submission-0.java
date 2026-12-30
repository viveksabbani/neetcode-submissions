class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList();
        recurse(result,0,0,"",n);
        return result;
    }
    private void recurse(List<String> result, int cB, int oB, String str,int n){
        if(cB+oB == 2*n){
            result.add(str);
            return;
        }
        if(oB<n){
            recurse(result,cB,oB+1,str+"(",n);
        }
        if(cB<oB){
            recurse(result,cB+1,oB,str+")",n);
        }
    }
}
