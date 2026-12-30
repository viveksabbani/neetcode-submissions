class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if(n==0)
            return 0;
        Set<Integer> set = new HashSet<>();
        for(int num: nums)
            set.add(num);
        int result=1;
        for(int num: nums){
            int curNum = num;
            int count = 0;
            if(!set.contains(num-1)){
                while(set.contains(curNum++))
                    count++;
                result = Math.max(count,result);   
            }
        }
        return result;
    }
}
