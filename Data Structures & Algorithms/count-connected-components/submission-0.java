class Solution {
    public int countComponents(int n, int[][] edges) {
        Map<Integer,Set<Integer>> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(i,new HashSet<>());
        }
        for(int[] edge: edges){
            map.get(edge[0]).add(edge[1]);
            map.get(edge[1]).add(edge[0]);
        }
        int count=0;
        boolean[] visited = new boolean[n];
        for(int i=0;i<n;i++){
            if(dfs(i,visited,map))
                count++;
        }
        return count;
    }

    private boolean dfs(int node, boolean[] visited, Map<Integer,Set<Integer>> map){
        if(visited[node])
            return false;
        visited[node]=true;
        
        for(int curNode: new ArrayList<>(map.get(node))){
            map.get(curNode).remove(node);
            map.get(node).remove(curNode);
            dfs(curNode,visited,map);
        }
        return true;
    }
}
