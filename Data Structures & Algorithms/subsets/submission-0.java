class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> tempArr = new ArrayList<>();
        helper(0,nums,result,tempArr);
        return result;
    }

    private void helper(int index, int[] nums, List<List<Integer>> result, List<Integer> tempArr){
        if(index==nums.length){
            result.add(new ArrayList<>(tempArr));
            return;
        }
        tempArr.add(nums[index]);
        helper(index+1,nums,result,tempArr);
        tempArr.remove(tempArr.size()-1);
        helper(index+1,nums,result,tempArr);
    }
}
