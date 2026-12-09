class Solution {
    public String countAndSay(int n) {
        if(n==1) return "1";
        if(n==2) return "11";
        if(n==3) return "21";
        int i=4;
        int id=0;
        String s="21";
        String st="";
        int l=0;
        int r=0;
        while(i<=n){
            int c=0;
            l=0;
            r=0;
            st="";
            while(r<s.length()){
                if(s.charAt(l)==s.charAt(r)){
                    c++;
                    r++;
                }
                else{
                    st+=String.valueOf(c)+s.charAt(l);
                    l=r;
                    c=0;
                }
            }
            st+=String.valueOf(c)+s.charAt(l);
            s=st;
            i++;
        }
        return st;
    }
}