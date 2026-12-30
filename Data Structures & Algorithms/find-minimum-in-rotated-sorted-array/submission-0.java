class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        // if(n==1 || nums[0]<nums[n-1])
        //     return nums[0];
        // return binarySearch(nums,0,n-1);
        //Iterative approach
        if(n==1)
            return nums[0];
        int start = 0, end = n-1;
        while(start<end){
            int mid = start+(end-start)/2;
            if(nums[mid]>nums[end])
                start = mid+1;
            else
                end = mid;
        }
        // return nums[start];
        return nums[end];
    }

    // private int binarySearch(int[] nums,int start, int end){
    //     if(start<end){
    //         int mid = start+(end-start)/2;
    //         // if(nums[start]<=nums[mid])
    //         //     {
    //         //         if(nums[mid]<nums[end])
    //         //             return binarySearch(nums,start,mid-1);
    //         //         return binarySearch(nums,mid+1,end);
    //         //     }
    //         // else
    //         //     return binarySearch(nums,start,mid);
    //         if(nums[mid]>nums[end])
    //             // start = mid+1;
    //             return binarySearch(nums,mid+1,end);
    //         else
    //             // end = mid;
    //             return binarySearch(nums,start,mid);
    //     }
    //     return nums[start];
    // }
}