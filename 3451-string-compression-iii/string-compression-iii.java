class Solution {
    public String compressedString(String word) {
        int l=0;
        int r=0;
        StringBuilder sb=new StringBuilder();
        while(r<word.length()){
            char ch=word.charAt(l);
            int c=0;
            while(r<word.length()&& word.charAt(r)==ch && c<9){
                r++;
                c++;
            }
            sb.append(String.valueOf(c)).append(ch);
            l=r;
        }
        return sb.toString();
    }
}