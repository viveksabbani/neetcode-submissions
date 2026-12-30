class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int totalWater = 0;
        // int maxLeft = height[0];
        // int maxRightPos=0;
        // for(int i=1;i<n;i++){
        //     if(height[i]<maxLeft){
        //         int j=i;
        //         while(j<n && j>=maxRightPos && height[j]>height[i])
        //             j++;
        //         if(j<n){
        //             maxRightPos = Math.max(maxRightPos,j);
        //             totalWater+=(Math.min(maxLeft,height[maxRightPos])-height[i]);
        //         }
        //     }
        //     maxLeft = Math.max(maxLeft,height[i]);
        // }
        // return totalWater;
        int left =0, right = n-1;
        int leftMax = height[left], rightMax = height[right];
        while(left<right){
            if(leftMax<rightMax){
                left++;
                leftMax = Math.max(leftMax,height[left]);
                totalWater+=leftMax-height[left];
            }else{
                right--;
                rightMax = Math.max(rightMax,height[right]);
                totalWater+=rightMax-height[right];
            }
        }
        return totalWater;
    }
}