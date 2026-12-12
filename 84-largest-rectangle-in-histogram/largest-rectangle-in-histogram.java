class Solution {
    public int largestRectangleArea(int[] height) {
        int[] pre=new int[height.length];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<height.length;i++){
            while(!st.isEmpty() && height[i]<=height[st.peek()]){
                st.pop();
            }
            if(st.isEmpty()) pre[i]=-1;
            else pre[i]=st.peek();
            st.push(i);
        }
        int[] next=new int[height.length];
        st=new Stack<>();
        for(int i=height.length-1;i>=0;i--){
            while(!st.isEmpty() && height[i]<=height[st.peek()]){
                st.pop();
            }
            if(st.isEmpty()) next[i]=height.length;
            else next[i]=st.peek();
            st.push(i);
        }
        int m=0;
        for(int i=0;i<height.length;i++){
            m=Math.max((height[i]*(next[i]-pre[i]-1)),m);
        }
        return m;

    }
}