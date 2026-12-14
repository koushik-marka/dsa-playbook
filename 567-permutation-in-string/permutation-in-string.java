class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int fqp[]=new int[26];
        int fqs[]=new int[26];
        if(s1.length()>s2.length()) return false;
        for(int i=0;i<s1.length();i++){
            fqp[s1.charAt(i)-'a']++;
            fqs[s2.charAt(i)-'a']++;
        }
        int i=0;
        int j=s1.length()-1;
        while(j<s2.length()-1){
            if(Arrays.equals(fqp,fqs)){
                return true;
            }
            fqs[s2.charAt(i)-'a']--;
            fqs[s2.charAt(j+1)-'a']++;
            i++;
            j++;
        }
        if(Arrays.equals(fqp,fqs)) return true;
        return false;
    }
}