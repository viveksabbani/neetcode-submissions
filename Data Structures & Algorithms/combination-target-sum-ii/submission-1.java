class Solution {
    private Set<List<Integer>> result;
    // private Set<List<Integer>> set;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        result = new HashSet();
        helper(candidates,target,new ArrayList(),0);
        return new ArrayList(result);
    }
    private void helper(int[] nums, int target, List<Integer> cur, int index){
        if(target<0)
            return;
        if(target==0){
            result.add(new ArrayList(cur));
        }
        for(int i=index;i<nums.length;i++){
            cur.add(nums[i]);
            helper(nums,target-nums[i],cur,i+1);
            cur.remove(cur.size()-1);
        }
    }
}
