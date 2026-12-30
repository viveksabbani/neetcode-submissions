// class Solution {
//     public int[] topKFrequent(int[] nums, int k) {
//         int n = nums.length;
//         Map<Integer,Integer> map = new HashMap<>();
//         for(int num: nums)
//             map.put(num,1+map.getOrDefault(num,0));
//         PriorityQueue<Map.Entry<Integer,Integer>> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b.getValue(),a.getValue()));
//         for(Map.Entry<Integer,Integer> entry: map.entrySet())
//             maxHeap.add(entry);
//         int[] result = new int[k];
//         int i=0;
//         while(i<k)
//             result[i++]=maxHeap.poll().getKey();
//         return result;
//     }
// }


class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        for(int num: nums)
            map.put(num,1+map.getOrDefault(num,0));
        List<Integer>[] list = new ArrayList[n+1];
        for(int i=1;i<=n;i++)
            list[i]=new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry: map.entrySet())
            list[entry.getValue()].add(entry.getKey());
        int[] result = new int[k];
        int i=0;
        for(int j=n;j>0;j--){
            for(int num: list[j]){
                result[i++]=num;
                if(i==k)
                    return result;
            }
        }
        return result;
    }
}