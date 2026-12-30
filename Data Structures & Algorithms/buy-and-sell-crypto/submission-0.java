class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int maxProfit = 0;
        int i = 0, j=0;
        for(int k=1;k<n;k++){
            if(prices[k]<prices[i])
                i=k;
            if(prices[k]>prices[i] && k>i){
                j=k;
                maxProfit = Math.max(maxProfit,prices[j]-prices[i]);
            }
            // if(j>i)
        }
        return maxProfit;
    }
}