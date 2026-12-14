class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans=new ArrayList<Integer>();
        int fqp[]=new int[26];
        int fqs[]=new int[26];
        if(p.length()>s.length()) return ans;
        for(int i=0;i<p.length();i++){
            fqp[p.charAt(i)-'a']++;
            fqs[s.charAt(i)-'a']++;
        }
        int i=0;
        int j=p.length()-1;
        while(j<s.length()-1){
            if(Arrays.equals(fqp,fqs)){
                ans.add(i);
            }
            fqs[s.charAt(i)-'a']--;
            fqs[s.charAt(j+1)-'a']++;
            i++;
            j++;
        }
        if(Arrays.equals(fqp,fqs)) ans.add(i);
        return ans;
    }
}