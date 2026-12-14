class Solution {
    public String orderlyQueue(String s, int k) {
        if(k==1){
            HashSet<String> hs=new HashSet<>();
            int l=s.length();
             String t=s+s;
             String ans=s;
            for(int i=0;i<l;i++){
                if(ans.compareTo(t.substring(i,l+i))>0){
                    ans=t.substring(i,l+i);
                }
            }
            return ans;
        }
        else{
            char arr[]=s.toCharArray();
            Arrays.sort(arr);
            return new String(arr);
        }
        
    }
}