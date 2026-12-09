class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer>q=new LinkedList<>();
        for(int s:students){
            q.offer(s);
        }
        int count=0;
        int i=0;
        while(!q.isEmpty() && count<q.size()){
            if(q.peek()==sandwiches[i]){
                count=0;
                q.poll();
                i++;
            }
            else{
                int x=q.poll();
                q.offer(x);
                count++;
            }
          
        }
        return count;
    }
}
