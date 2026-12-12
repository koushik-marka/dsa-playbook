class Solution {
    public long maxProduct(int[] nums) {
        long m=0;
        long sm=0;
        for(int x: nums){
            if(Math.abs(x)>Math.abs(m)){
                sm=m;
                m=Math.abs(x);
            }
            else if(Math.abs(x)>Math.abs(sm)){
                sm=Math.abs(x);
            }
        }
        return m*sm*100000;
    }
}