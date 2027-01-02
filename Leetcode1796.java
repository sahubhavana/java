class Solution {
    public int secondHighest(String s) {
        int ans=-1;
        int se=-1;
       
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int num =s.charAt(i)- '0';
               
                if(num>ans){
                    se=ans;
                    ans=num;
                   
                }
                else if(num < ans && num > se) {
                    se = num;
                }
            }
        }
        return se;
    }
}
