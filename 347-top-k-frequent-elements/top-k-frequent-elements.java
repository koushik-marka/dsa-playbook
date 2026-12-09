class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        ArrayList<Integer> al=new ArrayList<>(hm.keySet());
        int[] arr=new int[k];
        Collections.sort(al,(a,b)->Integer.compare(hm.get(b),hm.get(a)));
        for(int i=0;i<k;i++){
            arr[i]=al.get(i);
        }
        return arr;
    }
}