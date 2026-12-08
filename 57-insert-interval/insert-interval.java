class Solution {
    public int[][] insert(int[][] intervals, int[] n) {
        ArrayList<int[]> ans=new ArrayList<>();
        for(int i=0;i<intervals.length;i++){
            int[] cur=intervals[i];
            if(cur[1]<n[0]){
                ans.add(cur);
            }
            else if(cur[0]<=n[1]){
                n[0]=Math.min(cur[0],n[0]);
                n[1]=Math.max(cur[1],n[1]);
            }
            else{
                ans.add(n);
                n=cur;
            }
        }
        ans.add(n);
        return ans.toArray(new int[ans.size()][]);
    }
}