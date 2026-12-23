class Solution {
    public int maxSubArray(int[] nums) {
        int ms=nums[0];
        int s=nums[0];
        for(int i=1;i<nums.length;i++){
            s=Math.max(nums[i],nums[i]+s);
            ms=Math.max(s,ms);
        }
        return ms;

    }
}