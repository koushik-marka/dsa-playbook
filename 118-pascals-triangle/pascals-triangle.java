class Solution {
    public List<List<Integer>> generate(int n) {
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            int num=1;
            List<Integer> al=new ArrayList<>();
            for(int j=0;j<=i;j++){
                al.add(num);
                num=num*(i-j)/(j+1);
            }
            ans.add(al);
        }
        return ans;
    }
}