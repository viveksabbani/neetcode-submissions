class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] a = new int[26];
        for(int i=0;i<s.length();i++){
            a[s.charAt(i)-'a'] = i;
        }
        int start=0;
        List<Integer> result = new ArrayList<>();
        while(start<s.length()){
            int i=start;
            int end = a[s.charAt(i)-'a'];
            for(;i<=end;i++){
                end = Math.max(end,a[s.charAt(i)-'a']);
            }
            result.add(i-start);
            start = i;
        }
        return result;
    }
}