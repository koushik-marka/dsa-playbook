class Solution {
    void fun(int[][] arr,boolean[] vis,int i){
        if(vis[i]) return;
        vis[i]=true;
        for(int j=0;j<arr.length;j++){
            if(arr[i][j]==1 && !vis[j]){
                fun(arr,vis,j);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int c=0;
        boolean[] vis=new boolean[isConnected.length];
        for(int i=0;i<isConnected.length;i++){
            if(!vis[i]){
                c++;
                fun(isConnected,vis,i);
            }
        }
        return c;
    }
}