public class Solution {
    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        // Initialize the maximum product, minimum product, and result with the first element of the array
        int maxProduct = nums[0];
        int minProduct = nums[0];
        int result = nums[0];
        
        // Iterate through the array starting from the second element
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < 0) {
                // Swap the maximum and minimum products when encountering a negative number
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }
            
            // Update the maximum product and minimum product
            maxProduct = Math.max(nums[i], maxProduct * nums[i]);
            minProduct = Math.min(nums[i], minProduct * nums[i]);
            
            // Update the result with the maximum product found so far
            result = Math.max(result, maxProduct);
        }
        
        return result;
    }

    // public static void main(String[] args) {
    //     Solution solution = new Solution();
    //     int[] nums1 = {1, 2, -3, 4};
    //     System.out.println(solution.maxProduct(nums1)); // Output: 4
        
    //     int[] nums2 = {-2, -1};
    //     System.out.println(solution.maxProduct(nums2)); // Output: 2
    // }
}