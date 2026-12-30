class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        for(int num: nums)
            map.put(num,1+map.getOrDefault(num,0));
        PriorityQueue<Map.Entry<Integer,Integer>> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b.getValue(),a.getValue()));
        for(Map.Entry<Integer,Integer> entry: map.entrySet())
            maxHeap.add(entry);
        int[] result = new int[k];
        int i=0;
        while(i<k)
            result[i++]=maxHeap.poll().getKey();
        return result;
    }
}
