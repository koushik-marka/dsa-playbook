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
        int m=0;
        while(!q.isEmpty()){
            int s=q.size();
            for(int k=0;k<s;k++){
                int[] in=q.poll();
                for(int i=0;i<4;i++){
                    if(i==0){
                        if(in[0]-1<0) continue;
                        else{
                            if(grid[in[0]-1][in[1]]==1){
                                grid[in[0]-1][in[1]]=2;
                                q.add(new int[]{in[0]-1,in[1]});
                            }
                        }
                    }
                    else if(i==1){
                        if(in[1]-1<0) continue;
                        else{
                            if(grid[in[0]][in[1]-1]==1){
                                grid[in[0]][in[1]-1]=2;
                                q.add(new int[]{in[0],in[1]-1});
                            }
                        }
                    }
                    else if(i==2){
                        if(in[1]+1>=grid[0].length) continue;
                        else{
                            if(grid[in[0]][in[1]+1]==1){
                                grid[in[0]][in[1]+1]=2;
                                q.add(new int[]{in[0],in[1]+1});
                            }
                        }
                    }
                    else if(i==3){
                        if(in[0]+1>=grid.length) continue;
                        else{
                            if(grid[in[0]+1][in[1]]==1){
                                grid[in[0]+1][in[1]]=2;
                                q.add(new int[]{in[0]+1,in[1]});
                            }
                        }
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