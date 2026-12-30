class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int solIndex  = map.getOrDefault(nums[i],-1);
            if(solIndex!=-1){
                return new int[]{solIndex,i};
            }
            map.put(target-nums[i],i);
        }
        return new int[]{0,0};
    }
}
