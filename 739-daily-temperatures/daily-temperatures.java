class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] pre=new int[temperatures.length];
        Stack<Integer> st=new Stack<>();
        for(int i=temperatures.length-1;i>=0;i--){
            while(!st.isEmpty() && temperatures[i]>=temperatures[st.peek()]){
                st.pop();
            }
            if(st.isEmpty()) pre[i]=0;
            else pre[i]=st.peek()-i;
            st.push(i);
        }
        return pre;
    }
}