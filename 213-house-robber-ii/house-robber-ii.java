class Solution {
    int find(int nums[],int idx,int e,int[] dp){
        if(idx>e) return 0;
        if(dp[idx]!=-1) return dp[idx];
        int pick=nums[idx]+ find(nums,idx+2,e,dp);
        int npick=find(nums,idx+1,e,dp);
        return dp[idx]=Math.max(pick,npick);
    }
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int dp[]=new int[nums.length];
        Arrays.fill(dp,-1);
        int a=find(nums,0,nums.length-2,dp);
        Arrays.fill(dp,-1);
        int b=find(nums,1,nums.length-1,dp);
        return Math.max(a,b);
    }
}