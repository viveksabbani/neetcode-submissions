class Solution {
    public int characterReplacement(String s, int k) {
        int[] map = new int[26];
        // for(char c: s.toCharArray()){
        //     map[c-'A']++;
        // }
        int l=0,r=0;
        int result=0;
        int maxFreq = 0;
        while(r<s.length()){
            map[s.charAt(r)-'A']++;
            maxFreq = Math.max(maxFreq,map[s.charAt(r)-'A']);
            while(r-l+1-maxFreq>k){
                map[s.charAt(l)-'A']--;
                l++;
            }
            // if(r-l+1-maxCount(map)<=k){
            //     result = Math.max(result,r-l+1);
            //     r++;
            // }
            // else{
            // }
            result = Math.max(result,r-l+1);
            r++;
        }
        return result;
    }
    // private int maxCount(int[] arr){
    //     int mCount = 0;
    //     for(int count: arr){
    //         mCount = Math.max(mCount,count);
    //     }
    //     return mCount;
    // }
}
