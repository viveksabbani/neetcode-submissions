class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parents = new int[n+1];
        int[] rank = new int[n+1];
        for(int i=1;i<n+1;i++){
            parents[i] = i;
            rank[i]= 1;
        }
        for(int[] edge: edges){
            if(!union(edge[0],edge[1],parents,rank)){
                return edge;
            }
        }
        return new int[]{};
    }

    private int find(int p, int[] par){
        while(p!=par[p]){
            par[p] = par[par[p]];
            p = par[p];
        }
        return p;
    }

    private boolean union(int a, int b, int[] parents, int[] rank){
        int p1 = find(a,parents);
        int p2 = find(b,parents);
        if(p1==p2)
            return false;
        else if(rank[p1]>rank[p2]){
            parents[p2] = p1;
            rank[p1]+=rank[p2];
        }else{
            parents[p1] = p2;
            rank[p2]+=rank[p1];
        }
        return true;
    }
}