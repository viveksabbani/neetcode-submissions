class Solution {
    public int hammingWeight(int n) {
        int count=0;
        while(n>0){
            // System.out.println(n);
            count+=(n%2);
            n>>=1;
        }
        return count;
    }
}