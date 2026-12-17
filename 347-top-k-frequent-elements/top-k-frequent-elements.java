class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i : nums){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        PriorityQueue<Integer> pq=new PriorityQueue((a,b)-> hm.get(b)-hm.get(a));
        int arr[]=new int[k];
        for(int i: hm.keySet()) pq.add(i);
        for(int i=0;i<arr.length;i++){

            arr[i]=pq.poll();
        }
        return arr;
    }
}