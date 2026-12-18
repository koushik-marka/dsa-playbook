class Solution {
    public int maximumUnits(int[][] boxTypes, int n) {
        Arrays.sort(boxTypes,(a,b)->Integer.compare( b[1],a[1]));
        int i=0;
        int c=0;
        while(i<boxTypes.length && n>0){
            if(n>=boxTypes[i][0]){
                c+=boxTypes[i][0]*boxTypes[i][1];
                n-=boxTypes[i][0];
            }
            else if(n<boxTypes[i][0] && n!=0){
                c+=n*boxTypes[i][1];
                n=0;
            }
            i++;
        }
        return c;
    }
}