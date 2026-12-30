class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        // Collections.sort(tickets,(a,b)->a.get(1).compareTo(b.get(1)));
        Map<String,PriorityQueue<String>> map = new HashMap();
        for(List<String> ticket: tickets){
            PriorityQueue<String> cur = map.getOrDefault(ticket.get(0),new PriorityQueue<String>());
            cur.add(ticket.get(1));
            map.put(ticket.get(0),cur);
        }
        List<String> res = new ArrayList();
        dfs("JFK",map,res);
        Collections.reverse(res);
        return res;
    }
    private void dfs(String s, Map<String,PriorityQueue<String>> map, List<String> res){
        PriorityQueue<String> adjList = map.get(s);
        while(adjList!=null && !adjList.isEmpty()){
            String v = adjList.poll();
            dfs(v,map,res);
        }
        res.add(s);
    }
}