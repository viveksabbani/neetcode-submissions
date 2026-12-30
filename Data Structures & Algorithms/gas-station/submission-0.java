class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int gasSum=0,costSum=0;
        for(int i=0;i<n;i++){
            gasSum+=gas[i];
            costSum+=cost[i];
        }
        if(gasSum<costSum)
            return -1;
        int result = 0, total=0;
        for(int i=0;i<n;i++){
            total+=(gas[i]-cost[i]);
            if(total<0){
                total=0;
                result = i+1;
            }
        }
        return result;
    }
}