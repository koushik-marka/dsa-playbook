class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
        int arr[]=new int[numCourses];
        for(int i=0;i<prerequisites.length;i++){
            arr[prerequisites[i][0]]++;
        }
        ArrayList<Integer> ans=new ArrayList<>();
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0)q.add(i);
        }
        while(!q.isEmpty()){
            int node=q.poll();
            ans.add(node);
            for(int i:adj.get(node)){
                arr[i]--;
                if(arr[i]==0)q.add(i);
            }
        }
        if(ans.size()==numCourses){
            return ans.stream().mapToInt(Integer::intValue).toArray();
        }
        return new int[]{};
    }
}