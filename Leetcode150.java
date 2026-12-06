
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < tokens.length; i++) {
            String s = tokens[i];

            if(s.equals("+")) {
                int x = st.pop();
                int x1 = st.pop();
                st.push(x1 + x);
            }
            else if(s.equals("-")) {
                int x = st.pop();
                int x1 = st.pop();
                st.push(x1 - x);
            }
            else if(s.equals("*")) {
                int x = st.pop();
                int x1 = st.pop();
                st.push(x1 * x);
            }
            else if(s.equals("/")) {
                int x = st.pop();
                int x1 = st.pop();
                st.push(x1 / x);
            }
            else {
                st.push(Integer.parseInt(s));
            }
        }

        return st.peek();
    }
}
