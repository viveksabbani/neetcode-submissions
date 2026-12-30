class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        int i=0,j=n-1,sum;
        int[] result = new int[2];
        while(i<j){
            sum = numbers[i]+numbers[j];
            if(sum>target){
                j--;
            }else if(sum<target){
                i++;
            }else{
                break;
            }
        }
        result[0]=i+1;
        result[1]=j+1;
        return result;
    }
}