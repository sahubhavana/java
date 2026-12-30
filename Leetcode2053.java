class Solution {
    public String kthDistinct(String[] arr, int k) {
        int c=0;
        ArrayList<String>s=new ArrayList<>();
         for(int i=0;i<arr.length;i++){
               boolean a=false;
            for(int j=0;j<arr.length;j++){
             
                if(i!=j){
                    if(arr[i].equals(arr[j])){
                        a=true;
                        break;
                    }
                }
            }
            if(a==false){
                s.add(arr[i]);
            }
         }
         if(s.size()<k){
            return "";
         }
         else{
         return s.get(k-1);
        }
    }
}
