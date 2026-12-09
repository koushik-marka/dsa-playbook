class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> hm=new HashMap<>();
        int r=0;
        int l=0;
        int m=0;
        while(r<s.length()){
            char ch=s.charAt(r);
            if(hm.containsKey(ch)){
                int prev=hm.get(ch);
                if(prev>=l)
                l=prev+1;
                hm.put(ch,r);
            }
            else{
                hm.put(ch,r);
            }
            m=Math.max(m,r-l+1);
            r++;
        }
        return m;
    }
}