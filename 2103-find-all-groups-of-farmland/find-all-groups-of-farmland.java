class Solution {
    boolean t=false;
    void func(int[][] arr,int i,int j,int[] al,int[][] vis){
        if(i<0 || i>=arr.length ||j<0 || j>=arr[0].length) return;
        if(vis[i][j]==1 || arr[i][j]==0) return;
        t=true;
        vis[i][j]=1;
        al[2]=Math.max(al[2],i);
        al[3]=Math.max(al[3],j);
        func(arr,i+1,j,al,vis);
        func(arr,i,j+1,al,vis);
    }
    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> arr=new ArrayList<>();
        int [][] vis=new int[land.length][land[0].length];
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(land[i][j]==1 && vis[i][j]==0){
                    int[] cor=new int[4];
                    t=false;
                    cor[0]=i;
                    cor[1]=j;
                    func(land,i,j,cor,vis);
                    if(t)arr.add(cor);
                }
            }
        }
        int[][] ans=arr.toArray(new int[arr.size()][]);
        return ans;

    }
}