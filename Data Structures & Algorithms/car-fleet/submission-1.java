class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int res=0;
        double[] time = new double[target];
        for(int i=0;i<n;i++){
            time[position[i]] = (target-position[i])/(double)speed[i];
        }
        double maxTime = 0L;
        for(int i=target-1;i>-1;i--){
            double cur = time[i];
            if(cur>maxTime){
                maxTime= time[i];
                res++;
            }
        }
        return res;
    }
}