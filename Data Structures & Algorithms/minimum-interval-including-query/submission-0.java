// class Solution {
//     public int[] minInterval(int[][] intervals, int[] queries) {
//         int[] res = new int[queries.length];
//         Map<Integer,Integer> map = new HashMap();
//         PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> Integer.compare(a[0],b[0]));
//         Arrays.sort(intervals, (a,b)-> a[0]-b[0]);
//         Arrays.sort(queries);
//         int i=0;
//         for(int q: queries){
//             while(i<intervals.length && intervals[i][0]<= q){
//                 int l = intervals[i][0];
//                 int r = intervals[i][1];
//                 pq.add(new int[]{r-l+1,r});
//                 i++;
//             }
//             while(!pq.isEmpty() && pq.peek()[1]<q)
//                 pq.poll();
//             map.put(q, pq.isEmpty()?-1:pq.peek()[0]);
//         }
//         for(i=0;i<queries.length;i++){
//             res[i]=map.get(queries[i]);
//         }
//         return res;
//     }
// }
public class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        Map<Integer, Integer> res = new HashMap<>();
        int i = 0;
        for (int q : Arrays.stream(queries).sorted().toArray()) {
            while (i < intervals.length && intervals[i][0] <= q) {
                int l = intervals[i][0];
                int r = intervals[i][1];
                minHeap.offer(new int[]{r - l + 1, r});
                i++;
            }

            while (!minHeap.isEmpty() && minHeap.peek()[1] < q) {
                minHeap.poll();
            }
            res.put(q, minHeap.isEmpty() ? -1 : minHeap.peek()[0]);
        }
        int[] result = new int[queries.length];
        for (int j = 0; j < queries.length; j++) {
            result[j] = res.get(queries[j]);
        }
        return result;
    }
}