class Solution {
    public String longestPalindrome(String s) {
        int[] result = new int[]{0,1};
        for(int i=0;i<s.length()-1;i++){
            int[] odd = isPalindrome(s,i,i);
            int[] even = isPalindrome(s,i,i+1);
            if(odd[1]-odd[0]-1>result[1]-result[0]-1){
                result[0]=odd[0];
                result[1]=odd[1];
            }
            if(even[1]-even[0]-1>result[1]-result[0]-1){
                result[0]=even[0];
                result[1]=even[1];
            }
        }
        return s.substring(result[0],result[1]);
    }
    private int[] isPalindrome(String s, int left, int right){
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            left--;
            right++;
        }
        // System.out.println("Left: "+left+" Right: "+right);
        return new int[]{left+1,right};
    }
}