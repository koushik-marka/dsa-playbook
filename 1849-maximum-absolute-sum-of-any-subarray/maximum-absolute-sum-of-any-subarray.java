class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int s=0;;
        int max=Integer.MIN_VALUE;
        int sm=0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){

            s=Math.max(nums[i],s+nums[i]);
            sm=Math.min(nums[i],sm+nums[i]);
            max=Math.max(s,max);
            min=Math.min(sm,min);
        }
        return Math.max(max,Math.abs(min));
    }
}