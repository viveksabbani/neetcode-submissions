class Solution {
    private List<List<Integer>> result;
    // private Set<List<Integer>> set;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        result = new ArrayList();
        // set = new HashSet();
        helper(nums,target,new ArrayList(),0);
        return result;
    }

    private void helper(int[] nums, int target, List<Integer> cur, int index){
        if(target<0)
            return;
        if(target==0){
            result.add(new ArrayList(cur));
        }
        for(int i=index;i<nums.length;i++){
            cur.add(nums[i]);
            helper(nums,target-nums[i],new ArrayList(cur),i);
            // helper(nums,target-nums[i], new ArrayList(cur),i+1);
            cur.remove(cur.size()-1);
        }
    }
}
