class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num: hand){
            map.put(num,1+map.getOrDefault(num,0));
        }
        List<Integer> list = new ArrayList<>(map.keySet());
        Collections.sort(list);
        int p = 0;
        while(p<list.size()){
            int cur = list.get(p);
            for(int i=cur;i<cur+groupSize;i++){
                int count = map.getOrDefault(i,0);
                if(count==0)
                    return false;
                count-=1;
                map.put(i,count);
                if(count==0){
                    if(i!=list.get(p))
                        return false;
                    p++;
                }
            }
        }
        return true;

        
    }
}
