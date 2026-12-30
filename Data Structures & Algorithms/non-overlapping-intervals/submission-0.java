class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)-> Integer.compare(a[1],b[1]));
        int prev = 0, res=0;
        for(int i=1;i<intervals.length;i++){
            if(intervals[prev][1]>intervals[i][0])
                res++;
            else
                prev = i;
        }
        return res;
    }
}