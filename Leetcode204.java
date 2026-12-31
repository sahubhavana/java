class Solution {
    public int countPrimes(int n) {
       
        int count=0;
        for(int i=2;i<n;i++){
            boolean c=false;
            for(int j = 2; j * j <= i; j++)
                if(i%j==0){
                    c=true;
                    break;
                }
            
            if(c==false){
                count++;
            }
        }
        return count;
    }
}
