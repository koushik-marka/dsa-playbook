class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0;
        int r=0;
        int t=k;
        int ans=0;
        while(r<nums.length){
            if(t>0){
                if(nums[r]==1){
                    r++;
                }
                else{
                    t--;
                    r++;
                }
                ans=Math.max(ans,r-l);
            }
            else if(t==0 && nums[r]==0){
                if(nums[l]==0){
                    t++;
                    l++;
                }
                else{
                    l++;
                }
            }
            else{
                r++;
                ans=Math.max(ans,r-l);
            }
        }
        return ans;
    }
}