class Solution {
    public boolean validTree(int n, int[][] edges) {
        Map<Integer,Set<Integer>> map = new HashMap<>();
        for(int i=0;i<n;i++)
            map.put(i,new HashSet<>());
        for(int[] edge: edges){
            if(edge[0]==edge[1])
                return false;
            map.get(edge[0]).add(edge[1]);
            map.get(edge[1]).add(edge[0]);
        }
        boolean[] visited = new boolean[n];
        if(!dfs(0,map,visited))
            return false;
        for(int i=0;i<n;i++){
            if(map.get(i).size()!=0)
                return false;
        }
        return true;
    }

    private boolean dfs(int node,Map<Integer,Set<Integer>> map,boolean[] visited){
        if(visited[node])
            return false;
        visited[node] = true;
        List<Integer> tempList = new ArrayList<>(map.get(node));
        for(int curNode: tempList){
            map.get(curNode).remove(node);
            map.get(node).remove(curNode);
            if(!dfs(curNode,map,visited))
                return false;
        }
        return true;
    }
}
