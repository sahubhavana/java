class Solution {
    public void reverseQueue(Queue<Integer> q) {
        // code here
        Stack<Integer> st=new Stack<>();
        while(!q.isEmpty()){
            
            int x=q.poll();
            st.push(x);
        }
        while(!st.isEmpty()){
            q.offer(st.peek());
            st.pop();
        }
    }
}
