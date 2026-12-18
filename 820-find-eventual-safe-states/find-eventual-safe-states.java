class Solution {

    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> ans=new ArrayList<>();
        ArrayList<ArrayList<Integer>> al=new ArrayList<>();
        for(int i=0;i<graph.length;i++) al.add(new ArrayList<>());
        for(int i=0 ;i<graph.length;i++){
            for(int j : graph[i]){
                al.get(j).add(i);
            }
        }
        int in[]=new int[graph.length];
        for(int i=0;i<graph.length;i++){
            for(int j: graph[i]) in[i]++;
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<graph.length;i++){
            if(in[i]==0) q.add(i);
        }
        while(!q.isEmpty()){
            int node =q.poll();
            ans.add(node);
            for(int i:al.get(node)){
                in[i]--;
                if(in[i]==0) q.add(i);
            }
        }
        Collections.sort(ans);
        return ans;

    }
}