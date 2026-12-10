class Solution {
    public String longestPalindrome(String s) {
        int ml=0;
        int mr=0;
        for(int i=0;i<s.length();i++){
            int l=i;
            int r=i+1;
            while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)){
                l--;
                r++;
            }
            if(r-l-1>mr-ml+1){
                mr=r-1;
                ml=l+1;
            }
             l=i-1;
             r=i+1;
            while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)){
                l--;
                r++;
            }
            if(r-l-1>mr-ml+1){
                mr=r-1;
                ml=l+1;
            }
        
        }
        return s.substring(ml,mr+1);
    }
}