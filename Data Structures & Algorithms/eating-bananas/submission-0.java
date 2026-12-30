class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxPile = 0;
        int result = 0;
        for(int pile: piles){
            maxPile = Math.max(maxPile,pile);
        }
        int l=1,r=maxPile;
        while(l<=r){
            int mid = (l+r)/2;
            long hours=0;
            for(int pile: piles){
                if(pile<mid)
                    hours++;
                else
                    hours+=Math.ceil((double)pile/mid);
            }
            if(hours<=h)
                {result = mid;
                r=mid-1;}
            else
                l=mid+1;
            // else{
            //     result = mid;
            //     break;
            // }
        }
        return result;
    }
}