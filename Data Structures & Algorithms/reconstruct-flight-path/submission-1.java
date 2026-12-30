class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String,PriorityQueue<String>> graph = new HashMap();
        for(List<String> ticket: tickets){
            graph.computeIfAbsent(ticket.get(0),k-> new PriorityQueue<>()).offer(ticket.get(1));
        }
        List<String> result = new ArrayList();
        dfs("JFK",graph,result);
        Collections.reverse(result);
        return result;
    }
    private void dfs(String s,Map<String,PriorityQueue<String>> graph,List<String> result){
        PriorityQueue<String> q = graph.get(s);
        while(q!=null && !q.isEmpty()){
            dfs(q.poll(),graph,result);
        }
        result.add(s);
    }
}
