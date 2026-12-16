class Solution {
    void dfs(ArrayList<ArrayList<Integer>> al,int s,int d,boolean[] vis){
        if(vis[s]) return;
        vis[s]=true;
        for(int i :al.get(s)){
            if(!vis[i]){
                dfs(al,i,d,vis);
            }
        }
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> al=new ArrayList<>();
        for(int i=0;i<n;i++){
            al.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            al.get(edges[i][0]).add(edges[i][1]);
            al.get(edges[i][1]).add(edges[i][0]);
        }
        boolean[] vis=new boolean[n];
        dfs(al,source,destination,vis);
        if(vis[destination]==true) return true;
        return false;
    }
}