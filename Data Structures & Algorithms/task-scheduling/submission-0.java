class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)-> Integer.compare(b[1],a[1]));
        int[] map = new int[26];
        for(char c: tasks){
            map[c-'A']++;
        }
        for(int i=0;i<26;i++){
            if(map[i]>0)
                heap.add(new int[]{i,map[i]});
        }
        int result =0;
        while(heap.size()!=0){
            int k = n;
            Queue<int[]> q = new LinkedList<>();
            while(k-->-1){
                if(!heap.isEmpty()){
                    int[] cur = heap.poll();
                    // System.out.println("Task: "+cur[0]+ ", Count: "+cur[1]);
                    cur[1]--;
                    if(cur[1]>0)
                        q.add(cur);
                }
                // System.out.println("Heap Size: "+ heap.size());
                result++;
                if(q.isEmpty() && heap.isEmpty())
                    break;
            }
            // System.out.println("Result: "+ result);
            for(int[] task: q){
                // if(task[1]>0)
                heap.add(task);
            }
        }
        return result;

    }
}