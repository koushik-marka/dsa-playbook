class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i: nums){
            pq.add(i);
        }
        while(k>0){
            int num=pq.poll();
            if(num==0){
                pq.add(num);
                k--;
                continue;
            }
            else if(num<0){
                pq.add(-(num));
                k--;
                continue;
            }else if(k%2!=0){
                pq.add(-(num));
                k=0;
                continue;
            }
            else{ pq.add(num); break;}
            
        }
        int s=0;
        while(!pq.isEmpty()){
            s+=pq.poll();
        }
        return s;
    }
}