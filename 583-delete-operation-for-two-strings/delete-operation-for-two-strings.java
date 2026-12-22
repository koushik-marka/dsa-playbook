class Solution {
    int ans=Integer.MAX_VALUE;
    int find(String s1,String s2,int i,int j,int[][] dp){
        if(i>=s1.length()) {
            
            return s2.length()-j;
        }
        if(j>=s2.length()){
            
            return s1.length()-i;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        } 
        if(s1.charAt(i)!=s2.charAt(j)){
            int l=1+find(s1,s2,i+1,j,dp);
            int r=1+find(s1,s2,i,j+1,dp);
            dp[i][j]=Math.min(l,r);

        }else{
            dp[i][j] =find(s1,s2,i+1,j+1,dp);

        }
        return dp[i][j];
    }
    public int minDistance(String word1, String word2) {
        int dp[][]=new int[word1.length()][word2.length()];
        for(int[] arr: dp){
            Arrays.fill(arr,-1);
        }
        
        return find(word1,word2,0,0,dp);
        
    }
}