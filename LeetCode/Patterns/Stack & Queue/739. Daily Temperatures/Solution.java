class Solution {
    public int[] dailyTemperatures(int[] t) {
        int temp = 0;
        int n = t.length;
        Stack<Integer> st = new Stack<>();
        int[] res = new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && t[i]>t[st.peek()]){
                int prev = st.pop();
                res[prev] = i-prev;
            }
            st.push(i);
        }
        return res;
    }
}