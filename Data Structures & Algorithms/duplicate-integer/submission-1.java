class Solution {
    public boolean hasDuplicate(int[] nums) {
        // Arrays.sort(nums);
        // int val = nums[0];
        // for(int i=1;i<nums.length;i++){
        //     if(nums[i]==val)
        //         return true;
        //     val = nums[i];
        // }
        // return false;
        Set<Integer> set = new HashSet();
        for(int num: nums){
            if(set.contains(num))
                return true;
            set.add(num);
        }
        return false;
    }
}