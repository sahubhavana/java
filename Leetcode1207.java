class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int n=arr.length;
        
        HashMap<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < arr.length; i++) {
         map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
    }
    int[] a = new int[map.size()];
    int i=0;
    for (int val : map.values()) {
           a[i]=val;
           i++;
    }
   
    for(int j=0;j<a.length-1;j++){
        for(int k=j+1;k<a.length;k++){
           if(a[j]==a[k]){
              return false;
       
       }
        }
    }
    return true;
}
}
