class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i : nums){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        ArrayList<Integer> al=new ArrayList(hm.keySet());
        Collections.sort(al,(a,b)->Integer.compare(hm.get(b),hm.get(a)));
        int arr[]=new int[k];
        for(int i=0;i<arr.length;i++){
            arr[i]=al.get(i);
        }
        return arr;
    }
}