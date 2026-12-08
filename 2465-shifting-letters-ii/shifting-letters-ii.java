class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int arr[]=new int[s.length()];
        for(int i=0;i<shifts.length;i++){
            if(shifts[i][2]==1){
                if(shifts[i][1]==s.length()-1){
                    arr[shifts[i][0]]++;
                }
                else{
                    arr[shifts[i][0]]++;
                    arr[shifts[i][1]+1]--;
                }
            }
            else{
                if(shifts[i][1]==s.length()-1){
                    arr[shifts[i][0]]--;
                }
                else{
                    arr[shifts[i][0]]--;
                    arr[shifts[i][1]+1]++;
                }
            }
        }

        StringBuilder ans=new StringBuilder();
        for(int i=1;i<s.length();i++){
            arr[i]+=arr[i-1];
        }
        int st=0;
        for(int i=0;i<s.length();i++){
            st=((arr[i]%26)+26)%26;
            char ch=(char)('a'+((s.charAt(i)-'a')+st)%26);
            ans.append(ch);
        }
        return ans.toString();
    }
}