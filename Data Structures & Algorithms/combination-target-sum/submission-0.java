class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subSet = new ArrayList<>();
        helper(0,candidates,target,result,subSet);
        return result;
    }
    private void helper(int index, int[] nums, int target,List<List<Integer>> result,List<Integer> subSet){
        // if(target<0 || index == nums.length || result.contains(subSet))
        //     return;
        // if(target==0){
        //     result.add(new ArrayList<>(subSet));
        //     return;
        // }
        // subSet.add(nums[index]);
        // helper(index, nums, target-nums[index], result, subSet);
        // // helper(index+1,nums,target-nums[index], result, subSet);
        // subSet.remove(subSet.size()-1);
        // helper(index+1,nums,target,result, subSet);
        if(target<0)
            return;
        else if(target==0)
            result.add(new ArrayList<>(subSet));
        else{
            for(int i=index;i<nums.length;i++){
                subSet.add(nums[i]);
                helper(i,nums,target-nums[i],result,subSet);
                subSet.remove(subSet.size()-1);
            }
        }
    }
}