class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0") || num2.equals("0")){
            return "0";
        }
        int sum=0;
       
        int m=num1.length();
        int n=num2.length();
        int[]result=new int[n+m];
        for(int i=num1.length()-1;i>=0;i--){
            for(int j=num2.length()-1;j>=0;j--){
            int x=(num1.charAt(i)-'0')*(num2.charAt(j)-'0');
            sum=x+result[i+j+1];
            result[i+j+1]=sum%10;
            result[i+j]+=sum/10;
          
        }
        }
        StringBuilder ans = new StringBuilder();

        for (int x : result) {
            if (ans.length() == 0 && x == 0) {
                continue;
            }

            ans.append(x);
        }

        return ans.toString();

}
}
