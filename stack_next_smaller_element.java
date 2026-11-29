class Solution {
    static ArrayList<Integer> nextSmallerEle(int[] arr) {
        // code here
        int n=arr.length;
        int[]a=new int[n];
        Arrays.fill(a,-1);
      
        ArrayList<Integer>l=new ArrayList<>();
        Stack<int[]> st = new Stack<>();
        
        for(int i=0;i<n;i++){
            
            while(!st.isEmpty() && st.peek()[0]>arr[i]){
                a[st.peek()[1]]=arr[i];
                st.pop();
            }
            st.push(new int[]{arr[i],i});
        }
        for(int i=0;i<n;i++){
            l.add(a[i]);
        }
        return l;
    }
}
