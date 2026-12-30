class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        // Set<int[]> set = new HashSet();
        boolean[] result = new boolean[3];
        for(int[] triplet: triplets){
            if(triplet[0]<=target[0] && triplet[1]<=target[1] && triplet[2]<=target[2]){
                for(int i=0;i<3;i++){
                    if(triplet[i]==target[i])
                        result[i]=true;
                }
            }
                // set.add(triplet);
        }
        // System.out.println("Setsize: "+set.size());
        // for(int[] triplet: set){
        //     if(triplet[0]==target[0])
        //         result[0]=true;
        //     if(triplet[1]==target[1])
        //         result[1]=true;
        //     if(triplet[2]==target[2])
        //         result[2]=true;
        // }
        return result[0]&&result[1]&&result[2];
    }
}