class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs=new HashSet<>();
        int r=0;
        int l=0;
        int m=0;
        while(r<s.length()){
            char ch=s.charAt(r);
            if(!hs.contains(ch)){
                hs.add(ch);
                r++;
            }
            else{
                while(hs.contains(ch)){
                    hs.remove(s.charAt(l));
                    l++;
                }
            }
            m=Math.max(m,r-l);
        }
        return m;
    }
}