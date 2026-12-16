class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    void dfs(int[][] arr,int node,List<Integer> al){
        if(node==arr.length-1){
            al.add(node);
            ans.add(new ArrayList<>(al));
            al.remove(al.size()-1);
            return;
        }
        for(int i=0;i<arr[node].length;i++){
            al.add(node);
            dfs(arr,arr[node][i],al);
            al.remove(al.size()-1);
        }
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<Integer> al=new ArrayList<Integer>();
        dfs(graph,0,al);
        return ans;

    }
}