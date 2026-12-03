class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        ArrayList<Integer> list = new ArrayList<>();
        Deque<Integer> dq = new ArrayDeque<>();
        int n=nums.length;
        int[]ans=new int[n-k+1];
        int idx=0;
        //step1:first k element 
          for(int i=0;i<k;i++){
            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[i]){
                dq.pollLast();
            }
          
            dq.offerLast(i);
          }
            ans[idx]=nums[dq.peekFirst()];
            idx++;
          

          //step2:for remmaming after k element
        for(int i=k;i<nums.length;i++){
            while(!dq.isEmpty() && dq.peekFirst()<=i-k){
                dq.pollFirst();
            }
            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
           
          
           ans[idx]=nums[dq.peekFirst()];
           idx++;
        }
        return ans;
    }
}
