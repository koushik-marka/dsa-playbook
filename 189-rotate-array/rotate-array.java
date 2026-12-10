class Solution {
    public void rotate(int[] nums, int k) {
        int rot=k%nums.length;
        int l=0;
        int r=nums.length-1;
        while(l<r){
            int t=nums[l];
            nums[l]=nums[r];
            nums[r]=t;
            l++;
            r--;
        }
         l=0;
         r=rot-1;
        while(l<r){
            int t=nums[l];
            nums[l]=nums[r];
            nums[r]=t;
            l++;
            r--;
        }
        l=rot;
        r=nums.length-1;
        while(l<r){
            int t=nums[l];
            nums[l]=nums[r];
            nums[r]=t;
            l++;
            r--;
        }
    }
}