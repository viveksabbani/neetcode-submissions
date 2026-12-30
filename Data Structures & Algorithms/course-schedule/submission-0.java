class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> map = new HashMap();
        for(int i=0;i<numCourses;i++){
            map.put(i,new LinkedList<Integer>());
        }
        for(int[] p: prerequisites){
            map.get(p[0]).add(p[1]);
        }
        boolean[] visited = new boolean[numCourses];
        for(int course=0;course<numCourses;course++){
            if(!dfs(course,prerequisites,visited,map))
                return false;
        }
        return true;
    }

    private boolean dfs(int course, int[][] preReq, boolean[] visited, Map<Integer,List<Integer>> map){
        if(visited[course])
            return false;
        if(map.get(course).size()==0)
            return true;
        visited[course]=true;
        for(Integer c: map.get(course)){
            if(!dfs(c,preReq,visited,map))
                return false;
        }
        visited[course] = false;
        map.put(course,new LinkedList());
        return true;
    }
}

