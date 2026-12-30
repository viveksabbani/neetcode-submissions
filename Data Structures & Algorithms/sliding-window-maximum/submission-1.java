class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b[1],a[1]));
        for(int i=0;i<k-1;i++){
            maxHeap.add(new int[]{i,nums[i]});
        }
        int l=0,r=k-1,i=0;
        int[] result = new int[n-k+1];
        while(r<n){
            maxHeap.add(new int[]{r,nums[r]});
            while(maxHeap.peek()[0]<l)
                maxHeap.poll();
            result[i]=maxHeap.peek()[1];
            i++;
            l++;
            r++;
        }
        return result;
    }
}
