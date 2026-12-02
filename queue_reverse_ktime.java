class Solution {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {

        if(k > q.size() || k <= 0) {
            return q;
        }

        int n = q.size();
        int originalK = k;

        Stack<Integer> st = new Stack<>();

        while(k != 0) {
            st.push(q.poll());
            k--;
        }

        while(!st.isEmpty()) {
            q.offer(st.pop());
        }

        for(int i = 0; i < n - originalK; i++) {
            q.offer(q.poll());
        }

        return q;
    }
}
