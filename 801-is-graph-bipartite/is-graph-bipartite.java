class Solution {
    public boolean isBipartite(int[][] graph) {
        
        
        int arr[]=new int[graph.length];
        for(int j=0;j<graph.length;j++){
            if(arr[j]!=0) continue;
            Queue<Integer> q=new LinkedList<>();
            q.add(j);
            arr[j]=1;
            while(!q.isEmpty()){
                int node=q.poll();
                for(int i=0;i<graph[node].length;i++){
                    if(arr[graph[node][i]]==0){
                        arr[graph[node][i]]=arr[node]*-1;
                        q.add(graph[node][i]);
                    }
                    else if(arr[graph[node][i]]==arr[node]){
                        return false;
                    }
                }
            }
            
        }
        return true;
    }
}