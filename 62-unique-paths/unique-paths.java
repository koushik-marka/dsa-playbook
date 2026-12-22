class Solution {
    int find(int m,int n,int i,int j,int dp[][]){
        if(i==m-1 && j==n-1) return 1;
        if(i>=m || j>=n) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int down=find(m,n,i+1,j,dp);
        int right=find(m,n,i,j+1,dp);
        dp[i][j]=down+right;
        return dp[i][j];
    }
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m][n];
        for(int[] arr:dp){
            Arrays.fill(arr,-1);
        }
        return find(m,n,0,0,dp);
    }
}