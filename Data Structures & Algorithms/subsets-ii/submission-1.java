class Solution {
    List<List<Integer>> result;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        result = new ArrayList();
        Arrays.sort(nums);
        helper(nums,new ArrayList(),0);
        return result;
    }
    private void helper(int[] nums, List<Integer> cur, int index){
        if(index>nums.length)
            return;
        result.add(new ArrayList(cur));
        for(int i=index;i<nums.length;i++){
            if(i>index && nums[i]==nums[i-1])
                continue;
            cur.add(nums[i]);
            helper(nums,cur,i+1);
            cur.remove(cur.size()-1);
        }
    }
}
