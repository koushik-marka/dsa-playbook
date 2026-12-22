class Solution {
    int ans=0;
    int fun(int[] nums,int idx,int[] dp){
        if(idx>=nums.length){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int pick=nums[idx]+fun(nums,idx+2,dp);
        int npick=fun(nums,idx+1,dp);
        dp[idx]= Math.max(pick,npick);
        return dp[idx];

    }
    public int rob(int[] nums) {
        int dp[]=new int[nums.length];
        Arrays.fill(dp,-1);
        return fun(nums,0,dp);
    }
}