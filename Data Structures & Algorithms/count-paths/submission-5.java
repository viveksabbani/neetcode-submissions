class Solution {
    public int uniquePaths(int m, int n) {
        if(m>n){
            int temp = m^n;
            m^=temp;
            n^=temp;
        }
        int[] cur = new int[n];
        Arrays.fill(cur,1);
        for(int i=m-2;i>-1;i--){
            // int[] cur = new int[n+1];
            for(int j=n-2;j>-1;j--){
                cur[j]+=cur[j+1];
            }
            // prev = cur;
        }
        return cur[0];
    }
}
