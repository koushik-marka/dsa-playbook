class Solution {
    int[][] dp;
    int fun(String w1,String w2,int i,int j){
        if(i>=w1.length()){
            return w2.length()-j;
        }
        if(j>=w2.length()){
            return w1.length()-i;
        }
        if(dp[i][j]!=-1) return dp[i][j];
        if(w1.charAt(i)!=w2.charAt(j)){
            int a=1+fun(w1,w2,i+1,j);
            int b=1+fun(w1,w2,i,j+1);
            int c=1+fun(w1,w2,i+1,j+1);
            dp[i][j]=Math.min(c,Math.min(a,b));
        }
        else{
            dp[i][j]=fun(w1,w2,i+1,j+1);
        }
        return dp[i][j];
    }
    public int minDistance(String word1, String word2) {
        dp=new int[word1.length()][word2.length()];
        for(int[] arr: dp){
            Arrays.fill(arr,-1);
        }
        return fun(word1,word2,0,0);
    }
}