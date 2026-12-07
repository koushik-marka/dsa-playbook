class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int s=0;
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int sm=0;
        int t=0;
        for(int i=0;i<nums.length;i++){
            s=Math.max(nums[i],s+nums[i]);
            max=Math.max(s,max);
            sm=Math.min(nums[i],sm+nums[i]);
            min=Math.min(sm,min);
            t+=nums[i];
        }
        if(t-min==0){
            return max;
        } 
        if(t-min>max) return t-min;
        
        return max;
        
        
    }
}