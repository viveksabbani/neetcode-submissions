/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        Collections.sort(intervals,(a,b)-> Integer.compare(a.end,b.end));
        return helper(intervals);
    }
    private int helper(List<Interval> intervals){
        System.out.println(intervals.size());
        if(intervals.size()==0 || intervals.size()==1)
            return intervals.size();
        List<Interval> temp = new LinkedList();
        int prev = 0;
        for(int i=1;i<intervals.size();i++){
            if(intervals.get(i).start<intervals.get(prev).end)
                temp.add(intervals.get(i));
            else
                prev = i;
        }
        return 1+helper(temp);
    }
}
