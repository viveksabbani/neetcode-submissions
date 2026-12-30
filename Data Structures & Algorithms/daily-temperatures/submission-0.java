class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Stack<Integer> stack = new Stack();
        int[] result = new int[n];
        stack.push(n-1);
        for(int i=n-2;i>=0;i--){
            if(!stack.isEmpty()){
                while(!stack.isEmpty() && temperatures[i]>=temperatures[stack.peek()]){
                    stack.pop();
                }
                if(!stack.isEmpty())
                    result[i]=stack.peek()-i;
            }
            stack.add(i);
        }
        return result;
    }
}
