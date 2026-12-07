class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pre=new int[nums.length];
        int[] suf=new int[nums.length];
        int prep=nums[0];
        int sufp=nums[nums.length-1];
        pre[0]=1;
        suf[nums.length-1]=1;
        for(int i=1;i<nums.length;i++){
            pre[i]=prep;
            prep*=nums[i];
        }
        for(int i=nums.length-2;i>=0;i--){
            suf[i]=sufp;
            sufp*=nums[i];
        }
        int[] ans=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i]=pre[i]*suf[i];
        }
        return ans;
    }
}