class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue(Comparator.reverseOrder());
        for(int stone: stones){
            pq.add(stone);
        }
        while(pq.size()>1){
            // int stone1 = pq.poll();
            // int stone2 = pq.poll();
            // int result = Math.abs(stone1-stone2);
            int result = Math.abs(pq.poll()-pq.poll());
            if(result>0)
                pq.add(result);
        }
        return pq.size()==1?pq.poll():0;
    }
}