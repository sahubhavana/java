class MyQueue {
     Stack<Integer>st;
     Stack<Integer>st1;
    public MyQueue() {
        st=new Stack<>();
        st1=new Stack<>();
    }
    
    public void push(int x) {
        while(!st.isEmpty()){
            st1.push(st.peek());
            st.pop();
        }
        st.push(x);
    
        while(!st1.isEmpty()){
            st.push(st1.peek());
            st1.pop();
        }
    }
