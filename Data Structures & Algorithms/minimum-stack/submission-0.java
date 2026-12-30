class MinStack {
    private List<int[]> list;
    // private PriorityQueue<Integer> minHeap;
    public MinStack() {
        list = new ArrayList<>();
        // minHeap = new PriorityQueue<>();
    }
    
    public void push(int val) {
        int[] top = list.isEmpty()?new int[]{val,val}:list.get(list.size()-1);
        int minVal = top[1];
        if(val<minVal)
            minVal=val;
        list.add(new int[]{val,minVal});
        // System.out.println(val+", "+minVal);
    }
    
    public void pop() {
        list.remove(list.size()-1);
    }
    
    public int top() {
        return list.get(list.size()-1)[0];
    }
    
    public int getMin() {
        return list.get(list.size()-1)[1];
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */