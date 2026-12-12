class Solution {
    public String removeKdigits(String s, int k) {
        StringBuilder sb=new StringBuilder();
        if(k>=s.length()) return "0";
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            while(!st.isEmpty() &&k!=0 && ch<st.peek()){
                st.pop();
                k--;
            }
            st.push(ch);
        }
        
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        sb.reverse();
        while(k>0){
            sb.deleteCharAt(sb.length()-1);
            k--;
        }
        int i=0;
        while(i<sb.length()-1 &&sb.charAt(i)=='0'){
            i++;
        }
        if(i!=0){
            sb.delete(0,i);
        }

        return sb.toString();
    }
}