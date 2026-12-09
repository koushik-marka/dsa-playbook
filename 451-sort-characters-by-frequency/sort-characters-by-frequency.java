class Solution {
    public String frequencySort(String s) {
        StringBuilder sb=new StringBuilder();
        HashMap<Character,Integer> mp=new HashMap<>();
        for(int i=0;i<s.length();i++){
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }
        ArrayList<Character> al=new ArrayList<>(mp.keySet());
        Collections.sort(al,(a,b)-> mp.get(b)-mp.get(a));
        for(Character ch: al){
            while(mp.get(ch)>0){
                sb.append(ch);
                mp.put(ch,mp.get(ch)-1);
            }
        }
        return sb.toString();

    }
}