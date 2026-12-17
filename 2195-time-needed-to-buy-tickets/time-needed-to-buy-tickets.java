class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int c=0;
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<tickets.length;i++){
            q.add(i);
        }
        
        while(!q.isEmpty()){
            int n=q.poll();
            tickets[n]--;
            if(tickets[n]==0 && n==k){
                return c+1;
            }
            if(!(tickets[n]==0)){
                q.add(n);
            }
            c++;
        }
        return c+1;
    }
}