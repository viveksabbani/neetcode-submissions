class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int sum=0,carry=1;
        for(int i=n-1;i>-1;i--){
            sum=digits[i]+carry;
            carry=sum/10;
            digits[i]=sum%10;
        }
        int[] res;
        if(carry==1){
            res = new int[n+1];
            res[0]=1;
        }
        else
            res = new int[n];
        int i=res.length-1,j=n-1;
        while(j>-1)
            res[i--]=digits[j--];
        return res;
    }
}
