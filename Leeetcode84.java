class Solution {
    public void findprev(int[]heights,int[]prev){
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<heights.length;i++){
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]){
             st.pop();
            }
            if(st.isEmpty()){
                prev[i]=-1;
            }
            else{
                prev[i]=st.peek();
            }
            st.push(i);
        }

    }
    public void findnext(int[]heights,int[]next){
        Stack<Integer>st=new Stack<>();
        int n=heights.length;
        for(int i=heights.length-1;i>=0;i--){
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]){
             st.pop();
            }
            if(st.isEmpty()){
                next[i]=n;
            }
            else{
                next[i]=st.peek();
            }
            st.push(i);
        }
    }
    public int largestRectangleArea(int[] heights) {
        int maxarea=-1;
        int n=heights.length;
        int[]prev=new int[n];
        int[]next=new int[n];
        findprev(heights,prev);
        findnext(heights,next);
        for(int i=0;i<n;i++){
            int height=heights[i];
            int width=next[i]-prev[i]-1;
            int area=height*width;
            maxarea=Math.max(area,maxarea);
        }
        return maxarea;
    }
}
