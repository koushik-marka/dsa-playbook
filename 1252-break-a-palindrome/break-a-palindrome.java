class Solution {
    public String breakPalindrome(String palindrome) {
        if(palindrome.length()==1) return "";
        int l=palindrome.length()/2;
        for(int i=0;i<l;i++){
            if(palindrome.charAt(i)!='a'){
                String s= palindrome.substring(0,i)+"a"+palindrome.substring(i+1,palindrome.length());
                return s;
            }
        }
        return palindrome.substring(0,palindrome.length()-1)+"b";
    }
}