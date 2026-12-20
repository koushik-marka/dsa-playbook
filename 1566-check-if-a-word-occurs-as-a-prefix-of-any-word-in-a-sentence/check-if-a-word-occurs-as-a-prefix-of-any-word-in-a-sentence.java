class Solution {
    public int isPrefixOfWord(String sentence, String s) {
        String[] arr=sentence.split(" ");
        int p=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i].indexOf(s)==0){
                return i+1;
            }
        }
        return p;
    }
}