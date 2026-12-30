class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(String s: tokens){
            if("+-/*".contains(s)){
                int b = stack.pop();
                int a = stack.pop();
                int result=0;
                switch(s){
                    case "+":
                        result = a+b;
                        break;
                    case "-":
                        result = a-b;
                        break;
                    case "/":
                        result = a/b;
                        break;
                    case "*":
                        result = a*b;
                }
                stack.push(result);
            }else{
                stack.push(Integer.parseInt(s));
            }
        }
        return stack.pop();
    }
}