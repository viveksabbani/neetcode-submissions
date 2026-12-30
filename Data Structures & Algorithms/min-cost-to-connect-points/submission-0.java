class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        Map<Integer,List<int[]>> map = new HashMap();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int distance = Math.abs(points[i][0]-points[j][0])+Math.abs(points[i][1]-points[j][1]);
                map.computeIfAbsent(i,k->new ArrayList()).add(new int[]{j,distance});
                map.computeIfAbsent(j,k->new ArrayList()).add(new int[]{i,distance});
            }
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)->a[1]-b[1]);
        Set<Integer> visited = new HashSet();
        heap.add(new int[]{0,0});
        int res = 0;
        while(!heap.isEmpty()){
            int[] cur = heap.poll();
            int v = cur[0], curDistance = cur[1];
            if(visited.contains(v))
                continue;
            res+=curDistance;
            visited.add(v);
            if(visited.size()==n)
                return res;
            for(int[] edge: map.get(v)){
                if(!visited.contains(edge[0]))
                    heap.offer(edge);
            }

        }
        return res;
    }
}
