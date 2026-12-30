class MedianFinder {
    private PriorityQueue<Integer> maxHeap;
    private PriorityQueue<Integer> minHeap;

    public MedianFinder() {
        maxHeap = new PriorityQueue<>((a,b)->b-a);
        minHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if(maxHeap.size()==minHeap.size()){
            if(maxHeap.isEmpty() || num<=minHeap.peek())
                maxHeap.add(num);
            else{
                minHeap.add(num);
                maxHeap.add(minHeap.poll());
            }
        }
        else{
            if(num>=maxHeap.peek())
                minHeap.add(num);
            else{
                maxHeap.add(num);
                minHeap.add(maxHeap.poll());
            }
        }
    }
    
    public double findMedian() {
        double result;
        if(maxHeap.size()==minHeap.size()){
            result = (maxHeap.peek()+minHeap.peek())/(double)2;
        }else{
            result = maxHeap.peek();
        }
        return result;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */