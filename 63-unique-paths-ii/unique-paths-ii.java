class Solution {
    int func(int grid[][],int i,int j,int dp[][]){
        if(i==grid.length-1 && j==grid[0].length-1 && grid[i][j]!=1) return 1;
        if(i>=grid.length || j>=grid[0].length) return 0;
        if(grid[i][j]==1) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int down=func(grid,i+1,j,dp);
        int right=func(grid,i,j+1,dp);
        dp[i][j]=down+right;
        return dp[i][j];
        
    }
    public int uniquePathsWithObstacles(int[][] grid) {
        int[][] dp=new int[grid.length][grid[0].length];
        for(int arr[]:dp){
            Arrays.fill(arr,-1);
        }
        return func(grid,0,0,dp);
    }
}