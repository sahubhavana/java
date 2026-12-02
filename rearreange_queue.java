class Solution {
    public void rearrangeQueue(Queue<Integer> q) {
        // code here
        Queue<Integer> q1=new LinkedList<>();
        int x=q.size();
        int s=x/2;
        while(s>0){
            int y=q.poll();
            q1.offer(y);
            s--;
        }
        for(int i=0;i<x/2;i++){
            q.offer(q1.poll());
            q.offer(q.poll());
        }
        
    }
}
