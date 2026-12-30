class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(target-nums[i])){
                if(nums[i]==target-nums[i]){
                    if(i!=map.get(nums[i])){
                        result[0] = map.get(target-nums[i]);
                        result[1] = i;
                        break;
                    }else{
                        continue;
                    }
                }else{
                    result[0] = map.get(target-nums[i]);
                    result[1] = i;
                    break;
                }
            }else{
                map.put(nums[i],i);
            }
        }
//         for(int i=0;i<nums.length;i++){
//             map.put(nums[i],i);
//         }
//         for(int i=0;i<nums.length;i++){
            
//         }
        return result;
    }
}