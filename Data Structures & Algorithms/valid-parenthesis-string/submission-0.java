class Solution {
    public boolean checkValidString(String s) {
        int leftMin=0,leftMax=0;
        for(char c: s.toCharArray()){
            if(c=='('){
                leftMin+=1;
                leftMax+=1;
            }else if(c==')'){
                leftMin-=1;
                leftMax-=1;
            }else{
                leftMin-=1;
                leftMax+=1;
            }
            if(leftMin<0)
                leftMin=0;
            if(leftMax<0)
                return false;
        }
        return leftMin==0;
    }
}