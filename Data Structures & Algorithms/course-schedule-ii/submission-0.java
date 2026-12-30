class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> map = new HashMap();
        for(int i=0;i<numCourses;i++)
            map.put(i,new ArrayList<>());
        // List<List<Integer>> adjList = new ArrayList<>(numCourses);
        // for(int i=0;i<numCourses;i++)
        //     adjList.add(i,new ArrayList());
        // System.out.println(adjList.size());
        boolean[] visited = new boolean[numCourses];
        boolean[] resultAdd = new boolean[numCourses];
        for(int[] preReq: prerequisites)
            map.get(preReq[0]).add(preReq[1]);
            // adjList.get(preReq[0]).add(preReq[1]);
        List<Integer> result = new ArrayList();
        for(int i=0;i<numCourses;i++)
            if(!dfs(i,map,visited,result,resultAdd))
                return new int[]{};
        return result.stream().mapToInt(i->i).toArray();
    }

    // private boolean dfs(int course,List<List<Integer>> adjList, boolean[] visited, List<Integer> result, boolean[] resultAdd){
    //     if(visited[course])
    //         return false;
    //     if(adjList.get(course).size()!=0){
    //         visited[course] = true;
    //         for(Integer c: adjList.get(course)){
    //             if(!dfs(c,adjList,visited,result,resultAdd))
    //                 return false;
    //         }
    //         adjList.add(course,new ArrayList<>());
    //         visited[course] = false;
    //     }
    //     if(!resultAdd[course]){
    //         result.add(course);
    //         resultAdd[course] = true;
    //     }
    //     return true;
    // }
    private boolean dfs(int course,Map<Integer,List<Integer>> map, boolean[] visited, List<Integer> result, boolean[] resultAdd){
        if(visited[course])
            return false;
        if(map.get(course).size()!=0){
            visited[course] = true;
            for(Integer c: map.get(course)){
                if(!dfs(c,map,visited,result,resultAdd))
                    return false;
            }
            map.put(course, new ArrayList<>());
            visited[course] = false;
        }
        if(!resultAdd[course]){
            result.add(course);
            resultAdd[course] = true;
        }
        return true;
    }
}