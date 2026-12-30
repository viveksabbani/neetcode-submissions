class Solution {
    public boolean isValid(String s) {
        if(s.length()==1)
            return false;
        char[] cArr = s.toCharArray();
        Stack<Character> stack = new Stack<>();
        for(int i=0;i<cArr.length;i++){
            if(cArr[i]=='(' || cArr[i]== '[' || cArr[i]== '{'){
                stack.push(cArr[i]);
            }else{
                if(stack.isEmpty())
                    return false;
                char top = stack.pop();
                switch(cArr[i]){
                    case ')':
                        if(top=='('){
                            continue;
                        }else{
                            return false;
                        }
                    case '}':
                        if(top=='{'){
                            continue;
                        }else{
                            return false;
                        }
                    case ']':
                        if(top=='['){
                            continue;
                        }else{
                            return false;
                        }
                    default:
                }
                    
            }
        }
        if(!stack.isEmpty()){
            return false;
        }
        return true;
    }
}