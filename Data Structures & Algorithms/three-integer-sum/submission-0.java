class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(i>0 && nums[i-1]==nums[i])
                continue;
            int left = i+1, right = n-1;
            int sum = 0-nums[i];
            while(left<right){
                int curSum = nums[left]+nums[right];
                if(curSum<sum){
                    left++;
                }else if(curSum>sum){
                    right--;
                }else {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while(left<right && nums[left-1]==nums[left])
                        left++;
                    while(left<right && nums[right]==nums[right+1])
                        right--;
                    // ArrayList<Integer> list = new ArrayList<>();
                    // list.add(nums[i]);
                    // list.add(nums[left]);
                    // list.add(nums[right]);
                    // set.add(list);
                }
            }
        }
        // return new ArrayList<>(set);
        return result;
    }
}

