class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer,List<int[]>> map = new HashMap();
        for(int[] t: times){
            map.computeIfAbsent(t[0],T-> new ArrayList()).add(new int[]{t[1],t[2]});
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)->a[1]-b[1]);
        heap.add(new int[]{k,0});
        int res=0;
        Set<Integer> set = new HashSet();
        while(!heap.isEmpty()){
            int[] cur = heap.poll();
            int v = cur[0], time = cur[1];
            if(set.contains(v))
                continue;
            set.add(v);
            res = time;
            for(int[] arr: map.getOrDefault(v,Collections.emptyList())){
                if(!set.contains(arr[0]))
                    heap.offer(new int[]{arr[0],time+arr[1]});
            }
        }
        return set.size()==n?res:-1;
    }
}
