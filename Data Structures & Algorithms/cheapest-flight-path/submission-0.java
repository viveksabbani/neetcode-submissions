class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] distances = new int[101];
        Arrays.fill(distances,Integer.MAX_VALUE);
        Map<Integer,List<Pair<Integer,Integer>>> map = new HashMap();
        for(int[] f: flights){
            map.computeIfAbsent(f[0],a-> new ArrayList<>()).add(new Pair(f[1],f[2]));
        } 
        distances[src]=0;
        Queue<Pair<Integer,Integer>> q = new ArrayDeque<>();
        q.add(new Pair(src,0));
        int res = Integer.MAX_VALUE;
        while(!q.isEmpty() && k>-1){
            int size = q.size();
            while(size-->0){
                Pair<Integer,Integer> cur = q.poll();
                // if(cur.getKey()==dst)
                //     res = Math.min(res,distances[cur.getKey()]);
                // if(cur[2]==-1)
                //     continue;
                List<Pair<Integer,Integer>> neighbors = map.getOrDefault(cur.getKey(),new ArrayList<>());
                if(neighbors.size()==0)
                    continue;
                for(Pair<Integer,Integer> nei: neighbors){
                    if(distances[nei.getKey()]>cur.getValue()+nei.getValue()){
                        distances[nei.getKey()]=cur.getValue()+nei.getValue();
                        q.offer(new Pair(nei.getKey(),distances[nei.getKey()]));
                    }
                }
            }
            k--;
        }
        return distances[dst]==Integer.MAX_VALUE?-1:distances[dst];
    }
}