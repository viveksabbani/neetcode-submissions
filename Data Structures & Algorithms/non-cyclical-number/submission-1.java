class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet();
        int temp=0;
        while(!set.contains(n)){
            set.add(n);
            while(n>0){
                temp+=Math.pow(n%10,2);
                n/=10;
            }
            n=temp;
            temp=0;
        }
        return set.contains(1);
    }
}
