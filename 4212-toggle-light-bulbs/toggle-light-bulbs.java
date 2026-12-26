class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            mp.put(bulbs.get(i),mp.getOrDefault(bulbs.get(i),0)+1);
        }
        for(int i:mp.keySet()){
            if(mp.get(i)%2!=0){
                ans.add(i);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}