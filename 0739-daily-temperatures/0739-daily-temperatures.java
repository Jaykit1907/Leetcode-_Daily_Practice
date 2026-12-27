class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st=new Stack<>();
        int ans[]=new int[temperatures.length];
        for(int i=temperatures.length-1;i>=0;i--){
            int val=temperatures[i];
            if(st.size()==0){
                ans[i]=0;
                st.push(i);
            }
            else{
                if(val<temperatures[st.peek()]){
                    ans[i]=st.peek()-i;
                    st.push(i);
                }
                else{
                    while(st.size()>0 && val>=temperatures[st.peek()]){
                        st.pop();
                    }
                    if(st.size()==0){
                        ans[i]=0;
                        st.push(i);
                    }
                    else{
                        ans[i]=st.peek()-i;
                        st.push(i);
                    }
                }
            }
        }
        return ans;
    }
}