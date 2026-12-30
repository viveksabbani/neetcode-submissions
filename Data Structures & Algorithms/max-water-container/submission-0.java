class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int maxCapacity = 0;
        int i=0,j=n-1;
        while(i<j){
            maxCapacity = Math.max(maxCapacity,Math.min(heights[i],heights[j])*(j-i));
            if(heights[i]<heights[j]){
                i++;
            }else{
                j--;
            }
        }
        return maxCapacity;
    }
}
