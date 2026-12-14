class Solution {
    public String customSortString(String order, String s) {
        StringBuilder sb=new StringBuilder();
        int fq[]=new int[26];
        for(char ch:s.toCharArray()){
            fq[ch-'a']++;
        }
        for(int i=0;i<order.length();i++){
            while(fq[order.charAt(i)-'a']>0){
                sb.append(order.charAt(i));
                fq[order.charAt(i)-'a']--;
            }
        }
        for(int i=0;i<26;i++){
            while(fq[i]>0){
                sb.append((char)(i+'a'));
                fq[i]--;
            }
        }
        return sb.toString();
    }
}