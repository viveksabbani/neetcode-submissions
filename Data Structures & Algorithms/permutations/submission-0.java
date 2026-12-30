class Solution {
    List<List<Integer>> result;
    public List<List<Integer>> permute(int[] nums) {
        result = new ArrayList();
        helper(nums,new ArrayList(),0);
        return result;
    }
    private void helper(int[] nums, List<Integer> cur, int index){
        if(index==nums.length){
            result.add(new ArrayList(cur));
            return;
        }
        for(int i=index;i<nums.length;i++){
            cur.add(nums[i]);
            swap(nums,i,index);
            helper(nums,cur,index+1);
            cur.remove(cur.size()-1);
            swap(nums,i,index);
        }
    }
    private void swap(int[] arr, int a, int b){
        // arr[a]+=arr[b];
        // arr[b]=arr[a]-arr[b];
        // arr[a]-=arr[b];
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
