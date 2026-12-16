class Solution {
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int c=0;
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
                else if(grid[i][j]==1){
                    c++;
                }
            }
        }
        if(c==0) return 0;
        int[][] dir=new int[][]{{-1,0},{0,-1},{1,0},{0,1}};
        int m=0;
        while(!q.isEmpty()){
            int s=q.size();
            for(int k=0;k<s;k++){
                int[] in=q.poll();
                for(int[] d: dir){
                    int ni=in[0]+d[0];
                    int nj=in[1]+d[1];
                    if(ni>=0 && nj>=0 && ni<grid.length && nj<grid[0].length && grid[ni][nj]==1){
                        grid[ni][nj]=2;
                        q.add(new int[]{ni,nj});
                    }
                }
                
            }m++;
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    return -1;
                }
            }
        }
        return m-1;
        
    }
}