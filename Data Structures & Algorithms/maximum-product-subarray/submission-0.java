class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int result = Integer.MIN_VALUE;
        int prod1 = 1, prod2 =1;
        int i=0,j=n-1;
        while(i<n && j>=0){
            prod1*=nums[i];
            prod2*=nums[j];
            result = Math.max(result,Math.max(prod1,prod2));
            if(nums[i]==0)
                prod1=1;
            if(nums[j]==0)
                prod2=1;
            i++;
            j--;
        }
        return result;
        
    }
}