class MinStack {
    Stack<Integer>st;
    Stack<Integer>minst;

    public MinStack() {
        st=new Stack<>();
        minst=new Stack<>();
    }
    
    public void push(int value) {
        st.push(value);
        if(minst.isEmpty()||value<=minst.peek()){
            minst.push(value);
        }
    }
    
    public void pop() {
        if(st.peek().equals(minst.peek())){
            minst.pop();
        }
        st.pop();
    }
    
    public int top() {
        int x=st.peek();
        return x;
    }
    
    public int getMin() {
       int x=minst.peek();
        return x;
    }
}
