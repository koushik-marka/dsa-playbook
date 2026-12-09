class Solution {
    public String breakPalindrome(String palindrome) {
        if(palindrome.length()==1) return "";
        int l=palindrome.length()/2;
        StringBuilder sb=new StringBuilder(palindrome);
        for(int i=0;i<l;i++){
            if(palindrome.charAt(i)!='a'){
                sb.setCharAt(i,'a');
                return sb.toString();
            }
        }
        sb.setCharAt(palindrome.length()-1,'b');
        return sb.toString();
    }
}