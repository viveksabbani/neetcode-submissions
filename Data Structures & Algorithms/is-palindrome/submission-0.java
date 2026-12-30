class Solution {
    public boolean isPalindrome(String s) {
        // String str = s.toLowerCase();
        // System.out.println(str);
        int i=0,j=s.length()-1;
        while(i<=j){
            // int iCharVal = str.charAt(i)-'0';
            // int jCharVal = str.charAt(j)-'0';
            // System.out.println("iCharVal: "+iCharVal+" ,jCharVal: "+jCharVal);
            // if(!((iCharVal>=97 && iCharVal<=122)||(iCharVal>=48 && iCharVal<=57))){
            //     i++;
            //     continue;
            // }
            // if(!((jCharVal>=97 && jCharVal<=122)||(jCharVal>=48 && jCharVal<=57))){
            //     j--;
            //     continue;
            // }
            if(!Character.isLetterOrDigit(s.charAt(i))){
                i++;
            }else if(!Character.isLetterOrDigit(s.charAt(j))){
                j--;
            }else{
                if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j)))
                    return false;
                i++;
                j--;
            }
        //     if(iCharVal!=jCharVal)
        //         return false;
        //     i++;
        //     j--;
        }
        // if((str.length()%2==0&&i-j==0) ||(str.length()%2!=0 && i-j==2))
        //     return true;
        // return false;
        return true;
    }
}