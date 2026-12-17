class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int ans[]=new int[nums.length-k+1];
        Deque<Integer> q=new ArrayDeque<>();
        int i=0;
        int j=0;
        while(i<nums.length){
            if(!q.isEmpty() && q.peekFirst()<=i-k){
                q.pollFirst();
            }
            while(!q.isEmpty() && nums[q.peekLast()]<nums[i]){
                q.pollLast();
            }
            q.offerLast(i);
            if(i>=k-1){
                ans[j]=nums[q.peekFirst()];
                j++;
            }
            i++;
            

        }
        return ans;
    }
}