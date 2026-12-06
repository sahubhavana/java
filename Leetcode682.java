class Solution {
    public int calPoints(String[] operations) {
    Stack<Integer>st=new Stack<>();
    for(int i=0;i<operations.length;i++){
        String ch=operations[i];

        if(!st.isEmpty()&&ch.equals("C")){
            st.pop();
        }
        else if(ch.equals("D")){

            st.push(st.peek()*2);
        }

        else if(ch.equals("+")){
            int top=st.peek();
            st.pop();
            int sec=st.peek();
            st.push(top);
            int s=top+sec;
            st.push(s);
        }
        else{
             st.push(Integer.parseInt(ch));
        }
    }

    int sum=0;
    while(!st.isEmpty()){
        sum=sum+st.peek();
        st.pop();
    }
    return sum;
    }
}
